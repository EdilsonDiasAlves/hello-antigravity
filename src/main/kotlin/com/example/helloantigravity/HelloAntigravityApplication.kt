package com.example.helloantigravity

import io.swagger.v3.oas.annotations.OpenAPIDefinition
import io.swagger.v3.oas.annotations.info.Info
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
@OpenAPIDefinition(
    info = Info(
        title = "Hello Antigravity API",
        version = "1.0.0",
        description = "API Spring Boot em Kotlin com rota GET e Swagger UI"
    )
)
class HelloAntigravityApplication

fun main(args: Array<String>) {
    runApplication<HelloAntigravityApplication>(*args)
}
