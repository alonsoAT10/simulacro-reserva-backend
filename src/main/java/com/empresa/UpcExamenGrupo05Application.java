package com.empresa;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UpcExamenGrupo05Application {
    public static void main(String[] args) {
        String url = System.getenv("DATABASE_URL");
        if (url != null && !url.isBlank()) {
            URI uri = URI.create(url);
            String[] credentials = uri.getRawUserInfo().split(":", 2);
            System.setProperty("spring.datasource.url", "jdbc:postgresql://" + uri.getHost() + ":" + (uri.getPort() == -1 ? 5432 : uri.getPort()) + uri.getRawPath());
            System.setProperty("spring.datasource.username", URLDecoder.decode(credentials[0], StandardCharsets.UTF_8));
            System.setProperty("spring.datasource.password", URLDecoder.decode(credentials[1], StandardCharsets.UTF_8));
        }
        SpringApplication.run(UpcExamenGrupo05Application.class, args);
    }
}
