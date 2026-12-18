package org.example.bankaccountservice;

import java.math.BigDecimal;
import java.time.Instant;
import org.example.bankaccountservice.Entites.BankAccount;
import org.example.bankaccountservice.Enums.AccountType;
import org.example.bankaccountservice.Repositories.BankAccountRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BankAccountServiceApplicationTests {
    @Autowired
    private MockMvc mvc;
    @Autowired
    private JsonMapper json;
    @Autowired
    private BankAccountRepository accounts;

    @Test
    @Transactional
    void persistsAndReadsAnAccountThroughTheDao() {
        accounts.saveAndFlush(new BankAccount("dao-test", Instant.now(), new BigDecimal("123.45"),
                "MAD", AccountType.CURRENT_ACCOUNT));
        assertThat(accounts.findById("dao-test")).hasValueSatisfying(account -> {
            assertThat(account.getBalance()).isEqualByComparingTo("123.45");
            assertThat(account.getCurrency()).isEqualTo("MAD");
        });
    }

    @Test
    void exercisesTheRestCrudAndOpenApi() throws Exception {
        String input = """
                {"balance":123.45,"currency":"MAD","type":"SAVINGS_ACCOUNT"}
                """;
        String created = mvc.perform(post("/bankAccounts").contentType(MediaType.APPLICATION_JSON).content(input))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.balance").value(123.45))
                .andReturn().getResponse().getContentAsString();
        String id = json.readTree(created).path("id").asString();
        mvc.perform(put("/bankAccounts/" + id).contentType(MediaType.APPLICATION_JSON)
                        .content(input.replace("123.45", "999.25")))
                .andExpect(status().isOk()).andExpect(jsonPath("$.balance").value(999.25));
        mvc.perform(get("/bankAccounts/" + id))
                .andExpect(status().isOk()).andExpect(jsonPath("$.balance").value(999.25));
        mvc.perform(delete("/bankAccounts/" + id)).andExpect(status().isNoContent());
        mvc.perform(get("/bankAccounts/" + id)).andExpect(status().isNotFound());
        mvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.paths['/bankAccounts']").exists());
    }

    @Test
    void exposesTheSummaryProjectionAndGraphqlMutations() throws Exception {
        mvc.perform(get("/data/accounts").param("projection", "summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$._embedded.accounts[0].balance").exists())
                .andExpect(jsonPath("$._embedded.accounts[0].createdAt").doesNotExist());
        String mutation = """
                {"query":"mutation { createAccount(input: {balance: \\"51.25\\", currency: \\"MAD\\", type: SAVINGS_ACCOUNT}) { id balance } }"}
                """;
        mvc.perform(post("/graphql").contentType(MediaType.APPLICATION_JSON).content(mutation))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.errors").doesNotExist())
                .andExpect(jsonPath("$.data.createAccount.balance").value("51.25"));
        mvc.perform(post("/graphql").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"query\":\"{ accounts { id type } }\"}"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.data.accounts[0].id").exists());
    }
}
