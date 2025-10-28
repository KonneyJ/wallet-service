package org.konneyj.service;

import org.konneyj.model.OperationType;
import org.konneyj.model.WalletDto;

import java.util.UUID;

public interface WalletService {
    WalletDto makeDepositOrWithdraw(UUID walletId, OperationType type, int amount);

    WalletDto getWallet(UUID id);
}
