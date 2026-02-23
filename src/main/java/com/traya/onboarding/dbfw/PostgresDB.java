package com.traya.onboarding.dbfw;

import com.traya.onboarding.connector.PostgresConnector;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@Component
public class PostgresDB {

    private final JdbcTemplate primaryJdbcTemplate;
    private final JdbcTemplate analyticsJdbcTemplate;
    private final DataSource primaryDataSource;
    private final DataSource analyticsDataSource;

    @Autowired
    public PostgresDB(JdbcTemplate primaryJdbcTemplate, JdbcTemplate analyticsJdbcTemplate, PostgresConnector postgresConnector, DataSource analyticsDataSource) {
        this.primaryJdbcTemplate = postgresConnector.primaryJdbcTemplate();
        this.analyticsJdbcTemplate = postgresConnector.analyticsJdbcTemplate();
        this.primaryDataSource = postgresConnector.primaryDataSource();
        this.analyticsDataSource = postgresConnector.analyticsDataSource();
    }

    // TODO: Implement PostgreSQL operations (e.g., query, update) using primaryJdbcTemplate and analyticsJdbcTemplate
}
