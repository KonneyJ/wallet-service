package org.konneyj.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.konneyj.model.OperationType;
import org.konneyj.model.WalletDto;
import org.konneyj.model.WalletRequest;
import org.konneyj.service.WalletService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping(path = "/api/v1")
@RequiredArgsConstructor
public class WalletController {
    private final WalletService service;

    @PostMapping("/wallet")
    @ResponseStatus(HttpStatus.CREATED)
    public WalletDto makeDepositOrWithdraw(@Valid @RequestBody WalletRequest walletRequest) {
        log.info("POST /api/v1/wallet запрос with walletRequest {}", walletRequest);
        return service.makeDepositOrWithdraw(walletRequest);
    }

    @GetMapping("/wallets/{WALLET_UUID}")
    public WalletDto getWallet(@PathVariable UUID id) {
        log.info("GET /api/v1/wallets/{WALLET_UUID} запрос with id {}", id);
        return service.getWallet(id);
    }
}
