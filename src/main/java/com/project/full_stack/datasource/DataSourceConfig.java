package com.project.full_stack.datasource;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class DataSourceConfig {

    @Bean
    public DataSource dataSource() {
        Dotenv dotenv = Dotenv.load();
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(dotenv.get("DATASOURCE_URL"));
        config.setUsername(dotenv.get("DATASOURCE_USERNAME"));
        config.setPassword(dotenv.get("DATASOURCE_PASSWORD"));
        return new HikariDataSource(config);
    }
}
