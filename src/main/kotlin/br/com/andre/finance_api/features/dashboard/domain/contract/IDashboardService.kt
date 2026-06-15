package br.com.andre.finance_api.features.dashboard.domain.contract

import br.com.andre.finance_api.features.dashboard.data.dto.DashboardResponseDto
import java.util.UUID

interface IDashboardService {

    fun getDashboard(userId: UUID): DashboardResponseDto
}