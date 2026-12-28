package com.mikroservis.bolumservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BolumServiceApplication {

    private static final Logger logger = LoggerFactory.getLogger(BolumServiceApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(BolumServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner logConfigServerSettings(
            @Value("${spring.application.name}") String applicationName,
            @Value("${server.port:8080}") String serverPort,
            @Value("${bolum.servis.mesaj:Varsayilan mesaj}") String mesaj,
            @Value("${bolum.servis.versiyon:0.0.0}") String versiyon,
            @Value("${bolum.servis.yetkili:Tanimsiz}") String yetkili,
            @Value("${bolum.servis.maksimum-bolum-sayisi:0}") int maksimumBolumSayisi) {
        return args -> {
            logger.info("==========================================================");
            logger.info("BOLUM-SERVICE Config Server Ayarlari Basariyla Yuklendi:");
            logger.info("  Uygulama Adi         : {}", applicationName);
            logger.info("  Port                 : {}", serverPort);
            logger.info("  Mesaj                : {}", mesaj);
            logger.info("  Versiyon             : {}", versiyon);
            logger.info("  Yetkili Birim        : {}", yetkili);
            logger.info("  Maksimum Bolum Sayisi: {}", maksimumBolumSayisi);
            logger.info("==========================================================");
        };
    }
}
