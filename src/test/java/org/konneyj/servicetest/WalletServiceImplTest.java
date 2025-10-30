package org.konneyj.servicetest;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.konneyj.dto.WalletDto;
import org.konneyj.dto.WalletRequest;
import org.konneyj.model.OperationType;
import org.konneyj.model.Wallet;
import org.konneyj.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

@Transactional
@SpringBootTest(
        properties = "jdbc.url=jdbc:postgresql://localhost:5432/test",
        webEnvironment = SpringBootTest.WebEnvironment.NONE)
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class WalletServiceImplTest {
    private final EntityManager em;
    private final WalletService walletService;

    private WalletDto walletDto;
    private WalletRequest walletRequest;

    @BeforeEach
    public void setUp() {
        walletRequest = new WalletRequest();
        walletRequest.setWalletId(UUID.randomUUID());
        walletRequest.setType(OperationType.DEPOSIT);
        walletRequest.setAmount(1000);

        walletDto = new WalletDto();
        walletDto.setId(walletRequest.getWalletId());
        walletDto.setAmount(1000);
    }

    @Test
    void makeDepositOrWithdrawTest() {
        walletService.makeDepositOrWithdraw(walletRequest);

        TypedQuery<Wallet> query = em.createQuery("Select w from Wallet w where w.id = :id", Wallet.class);
        Wallet wallet = query.setParameter("id", walletRequest.getWalletId())
                .getSingleResult();

        assertThat(wallet.getId(), notNullValue());
        assertThat(wallet.getAmount(), equalTo(walletRequest.getAmount()));
    }

    @Test
    void getWalletByIdTest() {
        WalletDto savedWallet = walletService.makeDepositOrWithdraw(walletRequest);

        WalletDto wallet = walletService.getWallet(savedWallet.getId());

        assertThat(wallet, allOf(
                hasProperty("id", notNullValue()),
                hasProperty("amount", equalTo(wallet.getAmount()))
                ));
    }
}
