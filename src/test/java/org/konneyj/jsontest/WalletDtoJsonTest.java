package org.konneyj.jsontest;

import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.konneyj.dto.WalletDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.boot.test.json.JsonContent;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@JsonTest
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class WalletDtoJsonTest {
    private final JacksonTester<WalletDto> json;

    @Test
    void testWalletDto() throws Exception {
        WalletDto walletDto = new WalletDto(
                UUID.randomUUID(),
                1000);
        String id = walletDto.getId().toString();

        JsonContent<WalletDto> result = json.write(walletDto);

        assertThat(result).extractingJsonPathStringValue("$.id").isEqualTo(id);
        assertThat(result).extractingJsonPathNumberValue("$.amount").isEqualTo(1000);
    }
}
