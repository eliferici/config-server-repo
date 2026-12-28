package com.mikroservis.isciservice;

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
class IsciServiceApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void ayarlarEndpointCalisir() throws Exception {
        mockMvc.perform(get("/api/isciler/ayarlar"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.uygulamaAdi").value("ISCI-SERVICE"))
                .andExpect(jsonPath("$.mesaj").value("Test Isci Mesaji"));
    }

    @Test
    void isciListesiDoner() throws Exception {
        mockMvc.perform(get("/api/isciler"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.toplamIsci").value(4));
    }
}
