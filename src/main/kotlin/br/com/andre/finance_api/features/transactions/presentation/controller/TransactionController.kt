package br.com.andre.finance_api.features.transactions.presentation.controller

import br.com.andre.finance_api.features.transactions.data.dto.TransactionRequestDto
import br.com.andre.finance_api.features.transactions.data.dto.TransactionResponseDto
import br.com.andre.finance_api.features.transactions.data.service.TransactionServiceImpl
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/transaction")
class TransactionController(
    private val transactionServiceImpl: TransactionServiceImpl,
) {

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    fun getTransactions(@RequestHeader authorization: String): List<TransactionResponseDto>{
        var userId: UUID = UUID.fromString(authorization)
        return transactionServiceImpl.findbyUser(userId)
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createTransaction(@RequestHeader authorization: String, @RequestBody transactionRequestDto: TransactionRequestDto): UUID {
        var userId: UUID = UUID.fromString(authorization)
        return transactionServiceImpl.createTransaction(transactionRequestDto, userId)
    }
}