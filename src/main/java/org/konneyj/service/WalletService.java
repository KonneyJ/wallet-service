package org.konneyj.service;

import org.konneyj.model.OperationType;
import org.konneyj.model.WalletDto;
import org.konneyj.model.WalletRequest;

import java.util.UUID;

public interface WalletService {
    WalletDto makeDepositOrWithdraw(WalletRequest walletRequest);

    WalletDto getWallet(UUID id);
}
