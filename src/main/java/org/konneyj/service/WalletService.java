package org.konneyj.service;

import java.util.UUID;

public interface WalletService {
    void makeDepositOrWithdraw();

    void getWallet(UUID id);
}
