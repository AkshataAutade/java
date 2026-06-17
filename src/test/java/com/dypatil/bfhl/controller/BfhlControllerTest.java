package com.dypatil.bfhl.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BfhlControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testBfhlEndpoint_Success() throws Exception {
        String jsonPayload = "{\"data\": [\"A\", \"1\", \"22\", \"$\", \"B\", \"7\"]}";

        mockMvc.perform(post("/bfhl")
                .header("X-Request-Id", "REQ-TEST-1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonPayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true))
                .andExpect(jsonPath("$.request_id").value("REQ-TEST-1"))
                .andExpect(jsonPath("$.sum").value("30"))
                .andExpect(jsonPath("$.alphabet_count").value(2));
    }

    @Test
    void testBfhlEndpoint_ValidationError() throws Exception {
        String jsonPayload = "{}"; // Missing data field

        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonPayload))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.is_success").value(false))
                .andExpect(jsonPath("$.error_message").value("Invalid input format"));
    }
}
