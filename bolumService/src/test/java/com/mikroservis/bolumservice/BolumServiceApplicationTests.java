package com.mikroservis.bolumservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BolumServiceApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void ayarlarEndpointCalisir() throws Exception {
        mockMvc.perform(get("/api/bolumler/ayarlar"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.uygulamaAdi").value("BOLUM-SERVICE"))
                .andExpect(jsonPath("$.mesaj").value("Test Mesaji"));
    }

    @Test
    void bolumListesiDoner() throws Exception {
        mockMvc.perform(get("/api/bolumler"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.toplamBolum").value(4));
    }
}
