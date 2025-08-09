package com.alura.forumhub.config;

import org.flywaydb.core.Flyway;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class FlywayConfig {

    @Bean
    public Flyway flyway(DataSource dataSource) {
        Flyway flyway = Flyway.configure()
                .dataSource(dataSource)
                .baselineOnMigrate(true)
                .cleanDisabled(false)  // Habilita o comando clean se necessário
                .load();

        // Executa repair separadamente
        flyway.repair();
        flyway.migrate();
        return flyway;
    }
}