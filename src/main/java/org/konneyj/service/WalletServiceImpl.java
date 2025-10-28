package org.konneyj.service;

import lombok.RequiredArgsConstructor;
import org.konneyj.exception.IncorrectParamException;
import org.konneyj.exception.InsufficientFundsException;
import org.konneyj.exception.WalletNotFoundException;
import org.konneyj.mapper.WalletMapper;
import org.konneyj.model.OperationType;
import org.konneyj.model.Wallet;
import org.konneyj.model.WalletDto;
import org.konneyj.model.WalletRequest;
import org.konneyj.repository.WalletRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WalletServiceImpl implements WalletService {
    private final WalletMapper mapper;
    private final WalletRepository repository;

    @Override
    public WalletDto makeDepositOrWithdraw(WalletRequest walletRequest) {
        UUID id = walletRequest.getWalletId();
        Wallet wallet = repository.findById(id).orElseThrow(
                () -> new WalletNotFoundException("Кошелек с id = " + id + " не найден"));

        switch(walletRequest.getType()) {
            case DEPOSIT :
                int deposit = wallet.getAmount() + walletRequest.getAmount();
                wallet.setAmount(deposit);
                break;
            case WITHDRAW :
                int withdraw = wallet.getAmount() - walletRequest.getAmount();
                if (withdraw < 0) {
                    throw new InsufficientFundsException("На балансе недостаточно средств");
                }
                wallet.setAmount(withdraw);
                break;
            default:
                throw new IncorrectParamException("Некорректный тип операции: " + walletRequest.getType());
        }

        Wallet savedWallet = repository.save(wallet);
        return mapper.toWalletDto(wallet);
    }

    @Override
    public WalletDto getWallet(UUID id) {
        return mapper.toWalletDto(repository.findById(id).orElseThrow(
                () -> new WalletNotFoundException("Кошелек с id = " + id + " не найден")));
    }
}
