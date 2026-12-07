package io.javelin.core;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface QueryBuilder {
    QueryBuilder where(String column, Object value);

    Optional<Map<String, Object>> first();

    List<Map<String, Object>> get();

    List<Map<String, Object>> paginate(int page, int perPage);

    long insert(Map<String, Object> values);

    int update(Map<String, Object> values);

    int delete();

    /**
     * Narrows the columns returned by {@link #first()}, {@link #get()} and
     * {@link #paginate(int, int)}. Defaults to {@code *}.
     * Custom {@link Database} implementations may ignore this and return full rows.
     */
    default QueryBuilder select(String... columns) {
        return this;
    }

    /**
     * Orders results ascending by the given column.
     * Custom {@link Database} implementations may ignore ordering.
     */
    default QueryBuilder orderBy(String column) {
        return this;
    }

    /**
     * Orders results descending by the given column.
     * Custom {@link Database} implementations may ignore ordering.
     */
    default QueryBuilder orderByDesc(String column) {
        return this;
    }

    /**
     * Caps the number of rows returned by {@link #get()}.
     * Custom {@link Database} implementations may ignore this.
     */
    default QueryBuilder limit(int limit) {
        return this;
    }

    /**
     * Skips rows before returning results from {@link #get()}.
     * Custom {@link Database} implementations may ignore this.
     */
    default QueryBuilder offset(int offset) {
        return this;
    }

    /**
     * Adds a {@code WHERE column IN (...)} condition.
     * The default implementation is unsupported; JDBC and other
     * full implementations override it.
     */
    default QueryBuilder whereIn(String column, List<?> values) {
        throw new UnsupportedOperationException("whereIn is not supported");
    }

    /**
     * Adds a {@code WHERE column IS NULL} condition.
     */
    default QueryBuilder whereNull(String column) {
        throw new UnsupportedOperationException("whereNull is not supported");
    }

    /**
     * Adds a {@code WHERE column IS NOT NULL} condition.
     */
    default QueryBuilder whereNotNull(String column) {
        throw new UnsupportedOperationException("whereNotNull is not supported");
    }

    /**
     * Counts matching rows. The default implementation loads the rows;
     * JDBC overrides it with {@code SELECT COUNT(*)}.
     */
    default long count() {
        return get().size();
    }

    /**
     * Returns true when at least one row matches. The default implementation
     * loads the first row; JDBC overrides it with a {@code LIMIT 1} query.
     */
    default boolean exists() {
        return first().isPresent();
    }

    /**
     * Finds a row by primary key: {@code where("id", id).first()}.
     */
    default Optional<Map<String, Object>> find(Object id) {
        return where("id", id).first();
    }
}
