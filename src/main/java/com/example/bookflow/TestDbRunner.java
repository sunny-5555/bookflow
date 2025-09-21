package com.example.bookflow;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;

@Component
public class TestDbRunner implements CommandLineRunner {
    @Autowired
    private DataSource dataSource;

    @Override
    public void run(String... args) throws Exception {
        try (Connection con = dataSource.getConnection()) {
            System.out.println("✅ DB-Verbindung steht: " + con.getMetaData().getURL());
        }
    }
}
