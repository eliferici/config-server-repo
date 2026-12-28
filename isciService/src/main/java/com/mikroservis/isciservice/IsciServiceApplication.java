package com.mikroservis.isciservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class IsciServiceApplication {

    private static final Logger logger = LoggerFactory.getLogger(IsciServiceApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(IsciServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner logConfigServerSettings(
            @Value("${spring.application.name}") String applicationName,
            @Value("${server.port:8080}") String serverPort,
            @Value("${isci.servis.mesaj:Varsayilan mesaj}") String mesaj,
            @Value("${isci.servis.versiyon:0.0.0}") String versiyon,
            @Value("${isci.servis.calisma-saati:Tanimsiz}") String calismaSaati,
            @Value("${isci.servis.maksimum-izin-gunu:0}") int maksimumIzinGunu) {
        return args -> {
            logger.info("==========================================================");
            logger.info("ISCI-SERVICE Config Server Ayarlari Basariyla Yuklendi:");
            logger.info("  Uygulama Adi      : {}", applicationName);
            logger.info("  Port              : {}", serverPort);
            logger.info("  Mesaj             : {}", mesaj);
            logger.info("  Versiyon          : {}", versiyon);
            logger.info("  Calisma Saati     : {}", calismaSaati);
            logger.info("  Maksimum Izin Gunu: {}", maksimumIzinGunu);
            logger.info("==========================================================");
        };
    }
}
