package io.javelin.db.jdbc;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import io.javelin.core.Database;
import io.javelin.core.QueryBuilder;
import io.javelin.core.TransactionCallback;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class JdbcDatabase implements Database {
    private final HikariDataSource dataSource;
    private final SqlTimer timer;
    private final ThreadLocal<Connection> transactionConnection = new ThreadLocal<>();

    public JdbcDatabase(HikariConfig config) {
        this(config, SqlTimer.disabled());
    }

    public JdbcDatabase(HikariConfig config, SqlTimer timer) {
        this(new HikariDataSource(config), timer);
    }

    public JdbcDatabase(HikariDataSource dataSource, SqlTimer timer) {
        this.dataSource = dataSource;
        this.timer = timer;
    }

    public DataSource dataSource() {
        return dataSource;
    }

    Connection connection() throws java.sql.SQLException {
        Connection current = transactionConnection.get();
        return current != null ? current : dataSource.getConnection();
    }

    boolean inTransaction() {
        return transactionConnection.get() != null;
    }

    @Override
    public QueryBuilder table(String table) {
        return new JdbcQueryBuilder(this, table, timer);
    }

    @Override
    public int execute(String sql) {
        return timer.measure(sql, () -> executeInternal(sql));
    }

    @Override
    public List<Map<String, Object>> select(String sql, List<Object> bindings) {
        Objects.requireNonNull(sql, "sql");
        Objects.requireNonNull(bindings, "bindings");
        List<Object> copy = new ArrayList<>(bindings);
        return timer.measure(sql, () -> selectInternal(sql, copy));
    }

    @Override
    public int execute(String sql, List<Object> bindings) {
        Objects.requireNonNull(sql, "sql");
        Objects.requireNonNull(bindings, "bindings");
        List<Object> copy = new ArrayList<>(bindings);
        return timer.measure(sql, () -> executeBoundInternal(sql, copy));
    }

    private int executeBoundInternal(String sql, List<Object> bindings) {
        Connection connection = null;
        try {
            connection = connection();
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                for (int i = 0; i < bindings.size(); i++) {
                    statement.setObject(i + 1, bindings.get(i));
                }
                return statement.executeUpdate();
            }
        } catch (Exception exception) {
            throw new IllegalStateException("Statement failed", exception);
        } finally {
            closeIfNeeded(connection);
        }
    }

    private List<Map<String, Object>> selectInternal(String sql, List<Object> bindings) {
        Connection connection = null;
        try {
            connection = connection();
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                for (int i = 0; i < bindings.size(); i++) {
                    statement.setObject(i + 1, bindings.get(i));
                }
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

    private int executeInternal(String sql) {
        Connection connection = null;
        try {
            connection = connection();
            try (java.sql.Statement statement = connection.createStatement()) {
                return statement.executeUpdate(sql);
            }
        } catch (java.sql.SQLException exception) {
            throw new IllegalStateException("Unable to execute SQL", exception);
        } finally {
            closeIfNeeded(connection);
        }
    }

    @Override
    public <T> T transaction(TransactionCallback<T> callback) {
        if (inTransaction()) {
            try {
                return callback.run(this);
            } catch (Exception exception) {
                throw new IllegalStateException("Transaction failed", exception);
            }
        }
        try (Connection connection = dataSource.getConnection()) {
            connection.setAutoCommit(false);
            transactionConnection.set(connection);
            try {
                T result = callback.run(this);
                connection.commit();
                return result;
            } catch (Exception exception) {
                connection.rollback();
                throw new IllegalStateException("Transaction failed", exception);
            } finally {
                transactionConnection.remove();
                connection.setAutoCommit(true);
            }
        } catch (java.sql.SQLException exception) {
            throw new IllegalStateException("Unable to start transaction", exception);
        }
    }

    @Override
    public void close() {
        transactionConnection.remove();
        dataSource.close();
    }

    private void closeIfNeeded(Connection connection) {
        if (connection != null && !inTransaction()) {
            try {
                connection.close();
            } catch (java.sql.SQLException exception) {
                throw new IllegalStateException("Unable to close connection", exception);
            }
        }
    }
}
