package org.konneyj.service;

import org.konneyj.dto.WalletDto;
import org.konneyj.dto.WalletRequest;

import java.util.UUID;

public interface WalletService {
    WalletDto makeDepositOrWithdraw(WalletRequest walletRequest);

    WalletDto getWallet(UUID id);
}
