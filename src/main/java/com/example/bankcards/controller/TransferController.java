package com.example.bankcards.controller;

import com.example.bankcards.dto.request.TransferRequest;
import com.example.bankcards.entity.User;
import com.example.bankcards.service.TransferService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/transfers")
@RequiredArgsConstructor
public class TransferController {
    private final TransferService transferService;

    //Пользователь переводит между своими картами
    @PostMapping
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Перевод между своими картами")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Перевод выполнен"),
            @ApiResponse(responseCode = "400", description = "Ошибка бизнес-логики"),
            @ApiResponse(responseCode = "403", description = "Нет доступа")
    })

    public void transfer(@Valid @RequestBody TransferRequest request, @AuthenticationPrincipal User user) {
        transferService.transferBetweenOwnCards(request,user);
    }
}
