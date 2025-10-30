package controllertest;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.konneyj.controller.WalletController;
import org.konneyj.dto.WalletDto;
import org.konneyj.dto.WalletRequest;
import org.konneyj.model.OperationType;
import org.konneyj.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(controllers = WalletController.class)
class WalletControllerTest {
    @Autowired
    ObjectMapper mapper;

    @MockBean
    WalletService walletService;

    @Autowired
    private MockMvc mvc;

    private WalletRequest walletRequest;
    private WalletDto walletDto;

    @BeforeEach
    void setUp() {
        walletRequest = new WalletRequest(
                UUID.randomUUID(),
                OperationType.DEPOSIT,
                1000);

        walletDto = new WalletDto(
                walletRequest.getWalletId(),
                walletRequest.getAmount());
    }

    @SneakyThrows
    @Test
    void makeDepositOrWithdrawTest() {
        when(walletService.makeDepositOrWithdraw(any(WalletRequest.class)))
                .thenReturn(walletDto);

        mvc.perform(post("/api/v1/wallet")
                        .content(mapper.writeValueAsString(walletRequest))
                        .characterEncoding(StandardCharsets.UTF_8)
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.walletId", is(walletRequest.getWalletId()), UUID.class))
                .andExpect(jsonPath("$.type", is(walletRequest.getType())))
                .andExpect(jsonPath("$.amount", is(walletRequest.getAmount()), Integer.class));

        verify(walletService, times(1)).makeDepositOrWithdraw(any(WalletRequest.class));
    }

    @SneakyThrows
    @Test
    void getWalletByIdTest() {
        UUID walletId = walletRequest.getWalletId();

        when(walletService.getWallet(walletId)).thenReturn(walletDto);

        mvc.perform(get("/api/v1/wallets/{WALLET_UUID}", walletId)
                        .content(mapper.writeValueAsString(walletDto))
                        .characterEncoding(StandardCharsets.UTF_8)
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(walletDto.getId()), UUID.class))
                .andExpect(jsonPath("$.amount", is(walletDto.getAmount())));

        verify(walletService, times(1)).getWallet(walletId);
    }
}
