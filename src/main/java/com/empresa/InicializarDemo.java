package com.empresa;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.stereotype.Component;
@Component
public class InicializarDemo implements ApplicationRunner {
    private final DataSource dataSource;
    @Value("${DEMO_SEED:false}") private boolean seed;
    public InicializarDemo(DataSource dataSource) { this.dataSource = dataSource; }
    @Override public void run(ApplicationArguments args) throws Exception {
        if (!seed) return;
        try (var connection = dataSource.getConnection(); var statement = connection.createStatement();
             var result = statement.executeQuery("SELECT to_regclass('public.catalogo')")) {
            if (result.next() && result.getString(1) == null) {
                new ResourceDatabasePopulator(new ClassPathResource("SQL_postgresql.sql")).execute(dataSource);
            }
        }
    }
}
