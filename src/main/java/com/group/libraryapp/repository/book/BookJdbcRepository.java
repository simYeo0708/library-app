package com.group.libraryapp.repository.book;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class BookJdbcRepository {

    private JdbcTemplate jdbcTemplate;

    public BookJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void saveBook(String name){
        String sql = "INSERT INTO book (name) Values (?)";
        jdbcTemplate.update(sql, name);
    }

}
