package com.supportdesk;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// import lombok.Data;

@RestController
public class DatabaseController{

    private final JdbcTemplate jdbcTemplate;

    public DatabaseController(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/db-check")
    public String DBCheck(){
        String result = jdbcTemplate.queryForObject(
            "SELECT current_database()",
            String.class
        );

        return "Connection to database: "+ result;
    }
}
