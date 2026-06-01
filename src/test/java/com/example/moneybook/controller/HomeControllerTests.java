package com.example.moneybook.controller;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.time.LocalDate;
import com.example.moneybook.domain.Transaction;
import com.example.moneybook.domain.TransactionType;
import com.example.moneybook.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class HomeControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TransactionRepository transactionRepository;

    @BeforeEach
    void setUp() {
        transactionRepository.deleteAll();
    }

    @Test
    void rendersHomePage() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Personal Moneybook")))
                .andExpect(content().string(containsString("bg-sky-50")));
    }

    @Test
    void createsTransaction() throws Exception {
        mockMvc.perform(post("/transactions")
                        .param("type", "EXPENSE")
                        .param("title", "Lunch")
                        .param("category", "Food")
                        .param("amount", "12000")
                        .param("transactionDate", "2026-05-31"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Lunch")))
                .andExpect(content().string(containsString("Food")));
    }

    @Test
    void editsTransaction() throws Exception {
        Transaction transaction = transactionRepository.save(new Transaction(
                TransactionType.EXPENSE,
                "Lunch",
                "Food",
                BigDecimal.valueOf(12000),
                LocalDate.of(2026, 5, 31)
        ));

        mockMvc.perform(get("/transactions/" + transaction.getId() + "/edit"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Lunch")))
                .andExpect(content().string(containsString("Food")));

        mockMvc.perform(post("/transactions/" + transaction.getId())
                        .param("type", "INCOME")
                        .param("title", "Salary")
                        .param("category", "Work")
                        .param("amount", "3000000")
                        .param("transactionDate", "2026-06-01"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Salary")))
                .andExpect(content().string(containsString("Work")))
                .andExpect(content().string(containsString("3,000,000")));
    }
}
