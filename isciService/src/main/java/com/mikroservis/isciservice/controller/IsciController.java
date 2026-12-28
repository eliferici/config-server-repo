package com.mikroservis.isciservice.controller;

import com.mikroservis.isciservice.model.Isci;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/isciler")
@RefreshScope
public class IsciController {

    private static final List<Isci> ISCILER = List.of(
            new Isci(1L, "Ahmet Yilmaz", "Kidemli Yazilim Muhendisi", 1L),
            new Isci(2L, "Ayse Demir", "Sistem ve Ag Uzmani", 2L),
            new Isci(3L, "Mehmet Kaya", "Insan Kaynaklari Uzmani", 3L),
            new Isci(4L, "Zeynep Celik", "Ar-Ge Muhendisi", 4L)
    );

    @Value("${spring.application.name}")
    private String uygulamaAdi;

    @Value("${server.port:8080}")
    private String port;

    @Value("${isci.servis.mesaj:Varsayilan mesaj}")
    private String mesaj;

    @Value("${isci.servis.versiyon:0.0.0}")
    private String versiyon;

    @Value("${isci.servis.calisma-saati:Tanimsiz}")
    private String calismaSaati;

    @Value("${isci.servis.maksimum-izin-gunu:0}")
    private int maksimumIzinGunu;

    @GetMapping("/ayarlar")
    public Map<String, Object> getAyarlar() {
        Map<String, Object> ayarlar = new LinkedHashMap<>();
        ayarlar.put("uygulamaAdi", uygulamaAdi);
        ayarlar.put("port", port);
        ayarlar.put("mesaj", mesaj);
        ayarlar.put("versiyon", versiyon);
        ayarlar.put("calismaSaati", calismaSaati);
        ayarlar.put("maksimumIzinGunu", maksimumIzinGunu);
        ayarlar.put("kaynak", "Spring Cloud Config Server (GitHub)");
        return ayarlar;
    }

    @GetMapping
    public Map<String, Object> getTumIsciler() {
        Map<String, Object> yanit = new LinkedHashMap<>();
        yanit.put("servis", uygulamaAdi);
        yanit.put("port", port);
        yanit.put("mesaj", mesaj);
        yanit.put("toplamIsci", ISCILER.size());
        yanit.put("isciler", ISCILER);
        return yanit;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getIsciById(@PathVariable Long id) {
        return ISCILER.stream()
                .filter(isci -> isci.id().equals(id))
                .findFirst()
                .<ResponseEntity<Object>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("hata", "Isci bulunamadi", "id", id)));
    }
}
