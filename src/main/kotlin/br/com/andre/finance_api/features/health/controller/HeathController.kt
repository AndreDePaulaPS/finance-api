package br.com.andre.finance_api.features.health.controller

import br.com.andre.finance_api.features.health.dto.HealthResponse
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/health")
class HeathController {

    @GetMapping
    fun health(): HealthResponse {
       return HealthResponse("UP", "financy-api")
    }
}