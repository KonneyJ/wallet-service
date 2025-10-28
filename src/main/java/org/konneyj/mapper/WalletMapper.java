package org.konneyj.mapper;

import org.konneyj.model.Wallet;
import org.konneyj.model.WalletDto;
import org.springframework.stereotype.Component;

@Component("walletMapper")
public class WalletMapper {
    public static WalletDto toWalletDto(Wallet wallet) {
        return WalletDto.builder()
                .id(wallet.getId())
                .amount(wallet.getAmount())
                .build();
    }

    public static Wallet toWallet(WalletDto wallet) {
        return Wallet.builder()
                .id(wallet.getId())
                .amount(wallet.getAmount())
                .build();
    }
}
