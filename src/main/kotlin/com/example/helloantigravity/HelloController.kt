package com.example.helloantigravity

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

/**
 * Payload de resposta retornado pela rota GET.
 */
data class GreetingResponse(
    @field:Schema(description = "Mensagem de saudação", example = "hello antigravity")
    val text: String
)

/**
 * Controller REST com uma única rota GET de saudação.
 */
@RestController
@Tag(name = "Hello", description = "Endpoint de saudação")
class HelloController {

    @GetMapping("/hello")
    @Operation(
        summary = "Retorna uma saudação",
        description = "Retorna um JSON contendo { \"text\": \"hello antigravity\" }"
    )
    fun hello(): GreetingResponse = GreetingResponse(text = "hello antigravity")
}
