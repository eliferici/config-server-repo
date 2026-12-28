package com.mikroservis.bolumservice.controller;

import com.mikroservis.bolumservice.model.Bolum;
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
@RequestMapping("/api/bolumler")
@RefreshScope
public class BolumController {

    private static final List<Bolum> BOLUMLER = List.of(
            new Bolum(1L, "Yazilim Muhendisligi", "YZM", "Uygulama ve mikroservis gelistirme birimi"),
            new Bolum(2L, "Bilgi Islem", "BIM", "Altyapi, ag ve sistem yonetimi birimi"),
            new Bolum(3L, "Insan Kaynaklari", "IK", "Personel surecleri ve organizasyon birimi"),
            new Bolum(4L, "Arastirma ve Gelistirme", "ARGE", "Yeni teknoloji ve inovasyon birimi")
    );

    @Value("${spring.application.name}")
    private String uygulamaAdi;

    @Value("${server.port:8080}")
    private String port;

    @Value("${bolum.servis.mesaj:Varsayilan mesaj}")
    private String mesaj;

    @Value("${bolum.servis.versiyon:0.0.0}")
    private String versiyon;

    @Value("${bolum.servis.yetkili:Tanimsiz}")
    private String yetkili;

    @Value("${bolum.servis.maksimum-bolum-sayisi:0}")
    private int maksimumBolumSayisi;

    @GetMapping("/ayarlar")
    public Map<String, Object> getAyarlar() {
        Map<String, Object> ayarlar = new LinkedHashMap<>();
        ayarlar.put("uygulamaAdi", uygulamaAdi);
        ayarlar.put("port", port);
        ayarlar.put("mesaj", mesaj);
        ayarlar.put("versiyon", versiyon);
        ayarlar.put("yetkili", yetkili);
        ayarlar.put("maksimumBolumSayisi", maksimumBolumSayisi);
        ayarlar.put("kaynak", "Spring Cloud Config Server (GitHub)");
        return ayarlar;
    }

    @GetMapping
    public Map<String, Object> getTumBolumler() {
        Map<String, Object> yanit = new LinkedHashMap<>();
        yanit.put("servis", uygulamaAdi);
        yanit.put("port", port);
        yanit.put("mesaj", mesaj);
        yanit.put("toplamBolum", BOLUMLER.size());
        yanit.put("bolumler", BOLUMLER);
        return yanit;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getBolumById(@PathVariable Long id) {
        return BOLUMLER.stream()
                .filter(bolum -> bolum.id().equals(id))
                .findFirst()
                .<ResponseEntity<Object>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("hata", "Bolum bulunamadi", "id", id)));
    }
}
