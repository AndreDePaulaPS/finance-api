package br.com.andre.finance_api.features.dashboard.presentation.controller

import br.com.andre.finance_api.features.dashboard.data.dto.DashboardResponseDto
import br.com.andre.finance_api.features.dashboard.domain.contract.IDashboardService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/dashboard")
class DashboardController(
    private val dashboardService: IDashboardService
) {

    @GetMapping
    fun getDashboard(@RequestHeader Authorization: String): DashboardResponseDto {
        val userId = UUID.fromString(Authorization)

        return dashboardService.getDashboard(userId)
    }

}