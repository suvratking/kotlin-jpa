package com.suvrat.kotlin.jpa.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition
import io.swagger.v3.oas.annotations.info.Contact
import io.swagger.v3.oas.annotations.info.Info
import io.swagger.v3.oas.annotations.info.License
import io.swagger.v3.oas.annotations.servers.Server

@OpenAPIDefinition(
    info = Info(
        contact = Contact(name = "Suvrata Kumar Hada", email = "suvrat777@gmail.com"),
        description = "OpenApi documentation for Spring Security",
        title = "OpenApi specification - Login Module",
        version = "1.0",
        license = License(name = "Licence name", url = "https://some-url.com"),
        termsOfService = "Terms of service"
    ),
    servers = [
        Server(description = "Local ENV", url = "http://localhost:8080"),
        Server(description = "PROD ENV", url = "http://localhost:8080")
    ]
)
class OpenApiConfig {
}