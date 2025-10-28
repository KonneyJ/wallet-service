package org.konneyj.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.konneyj.model.OperationType;
import org.konneyj.model.WalletDto;
import org.konneyj.model.WalletRequest;
import org.konneyj.service.WalletService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path = "/api/v1")
@RequiredArgsConstructor
public class WalletController {
    private final WalletService service;

    @PostMapping("/wallet")
    @ResponseStatus(HttpStatus.CREATED)
    public WalletDto makeDepositOrWithdraw(@Valid @RequestBody WalletRequest walletRequest) {
        return service.makeDepositOrWithdraw(walletRequest);
    }

    @GetMapping("/wallets/{WALLET_UUID}")
    public WalletDto getWallet(@PathVariable UUID id) {
        return service.getWallet(id);
    }
}
