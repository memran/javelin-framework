package io.javelin.db.jdbc;

import io.javelin.core.QueryBuilder;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.StringJoiner;

final class JdbcQueryBuilder implements QueryBuilder {
    private final JdbcDatabase database;
    private final SqlTimer timer;
    private final String table;
    private final List<Condition> conditions = new ArrayList<>();
    private final List<String> selectedColumns = new ArrayList<>();
    private final List<Order> orders = new ArrayList<>();
    private Integer limit;
    private Integer offset;

    JdbcQueryBuilder(JdbcDatabase database, String table, SqlTimer timer) {
        this.database = Objects.requireNonNull(database, "database");
        this.table = DbIdentifiers.table(table);
        this.timer = Objects.requireNonNull(timer, "timer");
    }

    @Override
    public QueryBuilder where(String column, Object value) {
        conditions.add(new Condition(DbIdentifiers.column(column), Operator.EQUAL, value));
        return this;
    }

    @Override
    public QueryBuilder whereIn(String column, List<?> values) {
        Objects.requireNonNull(values, "values");
        if (values.isEmpty()) {
            throw new IllegalArgumentException("whereIn requires at least one value");
        }
        conditions.add(new Condition(DbIdentifiers.column(column), Operator.IN, List.copyOf(values)));
        return this;
    }

    @Override
    public QueryBuilder whereNull(String column) {
        conditions.add(new Condition(DbIdentifiers.column(column), Operator.IS_NULL, null));
        return this;
    }

    @Override
    public QueryBuilder whereNotNull(String column) {
        conditions.add(new Condition(DbIdentifiers.column(column), Operator.IS_NOT_NULL, null));
        return this;
    }

    @Override
    public QueryBuilder select(String... columns) {
        Objects.requireNonNull(columns, "columns");
        if (columns.length == 0) {
            throw new IllegalArgumentException("select requires at least one column");
        }
        selectedColumns.clear();
        for (String column : columns) {
            selectedColumns.add(DbIdentifiers.column(column));
        }
        return this;
    }

    @Override
    public QueryBuilder orderBy(String column) {
        orders.add(new Order(DbIdentifiers.column(column), true));
        return this;
    }

    @Override
    public QueryBuilder orderByDesc(String column) {
        orders.add(new Order(DbIdentifiers.column(column), false));
        return this;
    }

    @Override
    public QueryBuilder limit(int limit) {
        if (limit < 0) {
            throw new IllegalArgumentException("limit must be >= 0");
        }
        this.limit = limit;
        return this;
    }

    @Override
    public QueryBuilder offset(int offset) {
        if (offset < 0) {
            throw new IllegalArgumentException("offset must be >= 0");
        }
        this.offset = offset;
        return this;
    }

    @Override
    public Optional<Map<String, Object>> first() {
        return runSelect(1, null).stream().findFirst();
    }

    @Override
    public List<Map<String, Object>> get() {
        return runSelect(limit, offset);
    }

    @Override
    public List<Map<String, Object>> paginate(int page, int perPage) {
        if (perPage < 1) {
            throw new IllegalArgumentException("perPage must be >= 1");
        }
        int safeOffset = Math.max(0, page - 1) * perPage;
        return runSelect(perPage, safeOffset);
    }

    @Override
    public long count() {
        String sql = "select count(*) as aggregate from " + table + whereClause();
        List<Map<String, Object>> rows = timer.measure(sql, () -> selectInternal(sql, conditionValues()));
        Object value = rows.get(0).get("aggregate");
        if (value == null) {
            value = rows.get(0).values().stream().findFirst().orElse(0);
        }
        return ((Number) Objects.requireNonNull(value, "count")).longValue();
    }

    @Override
    public boolean exists() {
        String sql = "select 1 as exists_check from " + table + whereClause() + " limit 1";
        return !timer.measure(sql, () -> selectInternal(sql, conditionValues())).isEmpty();
    }

    @Override
    public long insert(Map<String, Object> values) {
        Objects.requireNonNull(values, "values");
        if (values.isEmpty()) {
            throw new IllegalArgumentException("insert requires at least one value");
        }
        StringJoiner columns = new StringJoiner(", ");
        StringJoiner placeholders = new StringJoiner(", ");
        values.keySet().forEach(column -> {
            columns.add(DbIdentifiers.column(column));
            placeholders.add("?");
        });
        String sql = "insert into " + table + " (" + columns + ") values (" + placeholders + ")";
        List<Object> bindings = new ArrayList<>(values.values());
        return timer.measure(sql, () -> insertInternal(sql, bindings));
    }

    private long insertInternal(String sql, List<Object> bindings) {
        Connection connection = null;
        try {
            connection = database.connection();
            try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                bind(statement, bindings);
                statement.executeUpdate();
                try (ResultSet keys = statement.getGeneratedKeys()) {
                    return keys.next() ? keys.getLong(1) : 0;
                }
            }
        } catch (Exception exception) {
            throw new IllegalStateException("Insert failed", exception);
        } finally {
            closeIfNeeded(connection);
        }
    }

    @Override
    public int update(Map<String, Object> values) {
        Objects.requireNonNull(values, "values");
        if (values.isEmpty()) {
            throw new IllegalArgumentException("update requires at least one value");
        }
        StringJoiner sets = new StringJoiner(", ");
        values.keySet().forEach(column -> sets.add(DbIdentifiers.column(column) + " = ?"));
        List<Object> bindings = new ArrayList<>(values.values());
        bindings.addAll(conditionValues());
        String sql = "update " + table + " set " + sets + whereClause();
        return execute(sql, bindings);
    }

    @Override
    public int delete() {
        return execute("delete from " + table + whereClause(), conditionValues());
    }

    private List<Map<String, Object>> runSelect(Integer limitOverride, Integer offsetOverride) {
        List<Object> bindings = conditionValues();
        StringBuilder sql = new StringBuilder(selectClause());
        sql.append(" from ").append(table).append(whereClause()).append(orderClause());
        if (limitOverride != null) {
            sql.append(" limit ?");
            bindings.add(limitOverride);
        } else if (limit != null) {
            sql.append(" limit ?");
            bindings.add(limit);
        }
        Integer effectiveOffset = limitOverride != null ? offsetOverride : offset;
        if (effectiveOffset != null) {
            sql.append(" offset ?");
            bindings.add(effectiveOffset);
        }
        String statement = sql.toString();
        return timer.measure(statement, () -> selectInternal(statement, bindings));
    }

    private List<Map<String, Object>> selectInternal(String sql, List<Object> bindings) {
        Connection connection = null;
        try {
            connection = database.connection();
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                bind(statement, bindings);
                try (ResultSet resultSet = statement.executeQuery()) {
                    return JdbcRows.read(resultSet);
                }
            }
        } catch (Exception exception) {
            throw new IllegalStateException("Select failed", exception);
        } finally {
            closeIfNeeded(connection);
        }
    }

    private int execute(String sql, List<Object> bindings) {
        return timer.measure(sql, () -> executeInternal(sql, bindings));
    }

    private int executeInternal(String sql, List<Object> bindings) {
        Connection connection = null;
        try {
            connection = database.connection();
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                bind(statement, bindings);
                return statement.executeUpdate();
            }
        } catch (Exception exception) {
            throw new IllegalStateException("Statement failed", exception);
        } finally {
            closeIfNeeded(connection);
        }
    }

    private void closeIfNeeded(Connection connection) {
        if (connection != null && !database.inTransaction()) {
            try {
                connection.close();
            } catch (java.sql.SQLException exception) {
                throw new IllegalStateException("Unable to close connection", exception);
            }
        }
    }

    private String selectClause() {
        if (selectedColumns.isEmpty()) {
            return "select *";
        }
        return "select " + String.join(", ", selectedColumns);
    }

    private String orderClause() {
        if (orders.isEmpty()) {
            return "";
        }
        StringJoiner joiner = new StringJoiner(", ", " order by ", "");
        orders.forEach(order -> joiner.add(order.column() + (order.ascending() ? " asc" : " desc")));
        return joiner.toString();
    }

    private String whereClause() {
        if (conditions.isEmpty()) {
            return "";
        }
        StringJoiner joiner = new StringJoiner(" and ", " where ", "");
        for (Condition condition : conditions) {
            switch (condition.operator()) {
                case EQUAL -> joiner.add(condition.column() + " = ?");
                case IN -> {
                    @SuppressWarnings("unchecked")
                    List<Object> in = (List<Object>) condition.value();
                    joiner.add(condition.column() + " in (" + String.join(", ", java.util.Collections.nCopies(in.size(), "?")) + ")");
                }
                case IS_NULL -> joiner.add(condition.column() + " is null");
                case IS_NOT_NULL -> joiner.add(condition.column() + " is not null");
            }
        }
        return joiner.toString();
    }

    private List<Object> conditionValues() {
        List<Object> bindings = new ArrayList<>();
        for (Condition condition : conditions) {
            switch (condition.operator()) {
                case EQUAL -> bindings.add(condition.value());
                case IN -> {
                    @SuppressWarnings("unchecked")
                    List<Object> in = (List<Object>) condition.value();
                    bindings.addAll(in);
                }
                case IS_NULL, IS_NOT_NULL -> {
                }
            }
        }
        return bindings;
    }

    private static void bind(PreparedStatement statement, List<Object> bindings) throws java.sql.SQLException {
        for (int i = 0; i < bindings.size(); i++) {
            statement.setObject(i + 1, bindings.get(i));
        }
    }

    private enum Operator {
        EQUAL, IN, IS_NULL, IS_NOT_NULL
    }

    private record Condition(String column, Operator operator, Object value) {
    }

    private record Order(String column, boolean ascending) {
    }
}
