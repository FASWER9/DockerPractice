package ru.practice.tasks;

import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class TaskRepository {
    private final JdbcTemplate jdbc;

    public TaskRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Task> findAll() {
        return jdbc.query("SELECT id, title, completed FROM tasks ORDER BY id",
                (rs, row) -> new Task(rs.getLong("id"), rs.getString("title"), rs.getBoolean("completed")));
    }

    public Task create(String title) {
        return jdbc.queryForObject("INSERT INTO tasks (title) VALUES (?) RETURNING id, title, completed",
                (rs, row) -> new Task(rs.getLong("id"), rs.getString("title"), rs.getBoolean("completed")), title);
    }
}
