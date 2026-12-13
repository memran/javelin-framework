package io.javelin.support;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;

/**
 * A single page of results: the items on this page plus the totals needed to
 * render pagination. Pair with {@link Collection#forPage(int, int)} for
 * in-memory lists or {@code QueryBuilder.limit/perPage offset} for databases:
 * {@code long offset = page.offset()}.
 */
public record Page<T>(List<T> items, long total, int page, int perPage) {
    public Page {
        Objects.requireNonNull(items, "items");
        if (total < 0) {
            throw new IllegalArgumentException("total must not be negative");
        }
        if (page < 1) {
            throw new IllegalArgumentException("page must be at least 1");
        }
        if (perPage < 1) {
            throw new IllegalArgumentException("perPage must be at least 1");
        }
        items = List.copyOf(items);
    }

    public static <T> Page<T> empty(int page, int perPage) {
        return new Page<>(List.of(), 0, page, perPage);
    }

    /**
     * Transforms the items (for example entities to DTOs) while keeping the
     * pagination metadata untouched.
     */
    public <R> Page<R> map(Function<? super T, ? extends R> mapper) {
        Objects.requireNonNull(mapper, "mapper");
        List<R> mapped = new ArrayList<>(items.size());
        for (T item : items) {
            mapped.add(mapper.apply(item));
        }
        return new Page<>(mapped, total, page, perPage);
    }

    public long totalPages() {
        if (total == 0) {
            return 0;
        }
        return (total + perPage - 1) / perPage;
    }

    public boolean hasMore() {
        return page < totalPages();
    }

    public boolean hasPrevious() {
        return page > 1;
    }

    public long offset() {
        return (long) (page - 1) * perPage;
    }
}
