package com.halversondm.jolt.transform.controller;

import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class GlamaControllerTest {

    private final MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new GlamaController()).build();

    @Test
    void returnsClaimJson() throws Exception {
        mockMvc.perform(get("/api/mcp/.well-known/glama.json"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                .andExpect(jsonPath("$['$schema']").value("https://glama.ai/mcp/schemas/connector.json"))
                .andExpect(jsonPath("$.claim").value("glama_claim_jJUkNLW6teXhnP1AD9KyhiNyaRlfeYtk"));
    }
}
