package org.konneyj.controller;

import lombok.RequiredArgsConstructor;
import org.konneyj.service.WalletService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path = "/api/v1")
@RequiredArgsConstructor
public class WalletController {
    private final WalletService service;

    @PostMapping("/wallet")
    public void makeDepositOrWithdraw() {
        service.makeDepositOrWithdraw();
    }

    @GetMapping("/wallets/{WALLET_UUID}")
    public void getWallet(@PathVariable UUID id) {
        service.getWallet(id);
    }
}
