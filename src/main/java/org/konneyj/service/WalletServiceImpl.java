package org.konneyj.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.konneyj.exception.IncorrectParamException;
import org.konneyj.exception.InsufficientFundsException;
import org.konneyj.exception.WalletNotFoundException;
import org.konneyj.mapper.WalletMapper;
import org.konneyj.model.Wallet;
import org.konneyj.dto.WalletDto;
import org.konneyj.dto.WalletRequest;
import org.konneyj.repository.WalletRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class WalletServiceImpl implements WalletService {
    private final WalletMapper mapper;
    private final WalletRepository repository;

    @Override
    public WalletDto makeDepositOrWithdraw(WalletRequest walletRequest) {
        log.info("Выполнение операции по зачислению/снятию денежных средств {}", walletRequest);
        UUID id = walletRequest.getWalletId();
        log.info("Получение кошелька с id {}", id);
        /*Wallet wallet = repository.findById(id).orElseThrow(
                () -> new WalletNotFoundException("Кошелек с id = " + id + " не найден"));
        log.info("Кошелек с id {} успешно найден", id);*/
        Wallet wallet = new Wallet();
        wallet.setId(walletRequest.getWalletId());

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
        log.info("Информация о зачислении/снятии денежных средств успешно сохранена");
        return mapper.toWalletDto(wallet);
    }

    @Override
    public WalletDto getWallet(UUID id) {
        log.info("Получение кошелька с id {}", id);
        Wallet wallet = repository.findById(id).orElseThrow(
                () -> new WalletNotFoundException("Кошелек с id = " + id + " не найден"));
        log.info("Кошелек с id {} успешно найден", id);
        return mapper.toWalletDto(wallet);
    }

}
