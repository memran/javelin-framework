package io.javelin.db.jdbc;

import com.zaxxer.hikari.HikariConfig;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class JdbcQueryBuilderTest {
    @TempDir
    private Path temp;

    private JdbcDatabase database() {
        Path file = temp.resolve("test-" + System.nanoTime() + ".db");
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:sqlite:" + file.toAbsolutePath());
        config.setMaximumPoolSize(1);
        JdbcDatabase database = new JdbcDatabase(config, SqlTimer.disabled());
        database.execute("create table users (id integer primary key autoincrement, name varchar(255) not null, age integer, email varchar(255))");
        return database;
    }

    @Test
    void filtersOrdersAndSlices() {
        try (JdbcDatabase database = database()) {
            database.table("users").insert(Map.of("name", "Alice", "age", 30));
            database.table("users").insert(Map.of("name", "Bob", "age", 25));
            database.table("users").insert(Map.of("name", "Carol", "age", 35));

            assertEquals(3L, database.table("users").count());
            assertTrue(database.table("users").where("name", "Alice").exists());
            assertFalse(database.table("users").where("name", "Nobody").exists());

            Optional<Map<String, Object>> alice = database.table("users").where("name", "Alice").first();
            assertTrue(alice.isPresent());
            assertEquals("Alice", alice.orElseThrow().get("name"));

            List<Map<String, Object>> ordered = database.table("users").orderByDesc("age").get();
            assertEquals(List.of("Carol", "Alice", "Bob"),
                    ordered.stream().map(row -> row.get("name")).toList());

            List<Map<String, Object>> page = database.table("users").orderBy("id").limit(1).offset(1).get();
            assertEquals(1, page.size());
            assertEquals("Bob", page.get(0).get("name"));

            List<Map<String, Object>> projected = database.table("users").select("name").orderBy("id").get();
            assertEquals(List.of("name"), projected.get(0).keySet().stream().toList());
        }
    }

    @Test
    void supportsInNullAndFindHelpers() {
        try (JdbcDatabase database = database()) {
            long alice = database.table("users").insert(Map.of("name", "Alice", "age", 30));
            database.table("users").insert(Map.of("name", "Bob", "age", 25));
            database.execute("insert into users (name, age) values ('NoAge', null)");

            assertEquals(2, database.table("users").whereIn("name", List.of("Alice", "Bob")).get().size());
            assertEquals(1, database.table("users").whereNull("age").get().size());
            assertEquals(2, database.table("users").whereNotNull("age").get().size());

            Optional<Map<String, Object>> found = database.table("users").find(alice);
            assertTrue(found.isPresent());
            assertEquals("Alice", found.orElseThrow().get("name"));
            assertTrue(database.table("users").find(999_999L).isEmpty());

            assertEquals(2, database.table("users").orderBy("id").paginate(1, 2).size());
            assertEquals(1, database.table("users").orderBy("id").paginate(2, 2).size());
        }
    }

    @Test
    void parameterizedExecuteBindsValues() {
        try (JdbcDatabase database = database()) {
            database.table("users").insert(Map.of("name", "Alice", "age", 30));
            database.table("users").insert(Map.of("name", "Bob", "age", 25));

            int updated = database.execute(
                    "update users set age = age + ? where age < ?", List.of(5, 30));

            assertEquals(1, updated);
            assertEquals(30, ((Number) database.table("users").where("name", "Bob").first()
                    .orElseThrow().get("age")).intValue());
        }
    }

    @Test
    void writesAndReadsRawSelects() {        try (JdbcDatabase database = database()) {
            long id = database.table("users").insert(Map.of("name", "Alice", "age", 30));
            assertTrue(id > 0);

            assertEquals(1, database.table("users").where("id", id).update(Map.of("age", 31)));
            assertEquals(31, ((Number) database.table("users").find(id).orElseThrow().get("age")).intValue());

            List<Map<String, Object>> rows = database.select(
                    "select name from users where age = ?", List.of(31));
            assertEquals(1, rows.size());
            assertEquals("Alice", rows.get(0).get("name"));

            List<String> names = database.select(
                    "select name from users where age = ?", List.of(31), row -> (String) row.get("name"));
            assertEquals(List.of("Alice"), names);

            assertEquals(1, database.table("users").where("id", id).delete());
            assertEquals(0L, database.table("users").count());
        }
    }

    @Test
    void rejectsInvalidIdentifiersAndValues() {
        try (JdbcDatabase database = database()) {
            assertThrows(IllegalArgumentException.class, () -> database.table("users; drop table users"));
            assertThrows(IllegalArgumentException.class, () -> database.table("users").where("name;--", "x").get());
            assertThrows(IllegalArgumentException.class, () -> database.table("users").select().get());
            assertThrows(IllegalArgumentException.class, () -> database.table("users").orderBy("age desc").get());
            assertThrows(IllegalArgumentException.class, () -> database.table("users").limit(-1));
            assertThrows(IllegalArgumentException.class, () -> database.table("users").offset(-1));
            assertThrows(IllegalArgumentException.class, () -> database.table("users").whereIn("name", List.of()));
            assertThrows(IllegalArgumentException.class, () -> database.table("users").insert(Map.of()));
            assertThrows(IllegalArgumentException.class, () -> database.table("users").update(Map.of()));
            assertThrows(IllegalArgumentException.class, () -> database.table("users").paginate(1, 0));
        }
    }
}
