package com.halversondm.jolt.transform.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GlamaController {

    private static final String GLAMA_JSON = """
            {
              "$schema": "https://glama.ai/mcp/schemas/connector.json",
              "claim": "glama_claim_jJUkNLW6teXhnP1AD9KyhiNyaRlfeYtk"
            }
            """;

    @GetMapping(value = "/api/mcp/.well-known/glama.json", produces = MediaType.APPLICATION_JSON_VALUE)
    public String glama() {
        return GLAMA_JSON;
    }
}
