package io.javelin.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface Database extends AutoCloseable {
    QueryBuilder table(String table);

    default int execute(String sql) {
        throw new UnsupportedOperationException("Raw SQL execution is not supported");
    }

    /**
     * Runs a parameterized INSERT/UPDATE/DELETE and returns the affected row
     * count. Values are bound, never concatenated. The default implementation
     * is unsupported; JDBC overrides it.
     */
    default int execute(String sql, List<Object> bindings) {
        throw new UnsupportedOperationException("Parameterized execute is not supported");
    }

    /**
     * Runs a parameterized SELECT and returns rows as maps.
     * Callers pass bindings separately so values are always bound,
     * never concatenated. The default implementation is unsupported;
     * JDBC overrides it.
     */
    default List<Map<String, Object>> select(String sql, List<Object> bindings) {
        throw new UnsupportedOperationException("Parameterized select is not supported");
    }

    /**
     * Runs a parameterized SELECT and maps each row with the given mapper.
     * The default implementation delegates to {@link #select(String, List)}.
     */
    default <T> List<T> select(String sql, List<Object> bindings, RowMapper<T> mapper) {
        Objects.requireNonNull(mapper, "mapper");
        List<T> mapped = new ArrayList<>();
        for (Map<String, Object> row : select(sql, bindings)) {
            mapped.add(mapper.map(row));
        }
        return List.copyOf(mapped);
    }

    <T> T transaction(TransactionCallback<T> callback);

    @Override
    void close();
}
