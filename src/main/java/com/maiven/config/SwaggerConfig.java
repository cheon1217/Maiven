package com.maiven.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Maiven Wedding Snapshot API",
                version = "v1.0",
                description = "웨딩 스냅샷 쇼핑몰 API 문서입니다."
        ),
        servers = {
                @Server(url = "http://localhost:8080", description = "Local")
        }
)
public class SwaggerConfig {
}
