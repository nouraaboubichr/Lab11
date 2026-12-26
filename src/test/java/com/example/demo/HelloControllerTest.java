package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HelloController.class)
@TestPropertySource(properties = "GREETING=Salut")
class HelloControllerTest {
    @Autowired MockMvc mvc;

    @Test
    void hello() throws Exception {
        mvc.perform(get("/hello")).andExpect(status().isOk())
            .andExpect(content().string("Bonjour depuis Spring Boot!"));
    }

    @Test
    void greet() throws Exception {
        mvc.perform(get("/greet")).andExpect(status().isOk())
            .andExpect(content().string("Salut depuis Spring Boot!"));
    }
}
