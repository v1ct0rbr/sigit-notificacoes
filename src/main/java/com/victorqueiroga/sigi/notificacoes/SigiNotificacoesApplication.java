package com.victorqueiroga.sigi.notificacoes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.victorqueiroga.sigi")
@EntityScan(basePackages = {"com.victorqueiroga.sigi.notificacoes", "com.victorqueiroga.sigi.core.group",
        "com.victorqueiroga.sigi.core.storage", "com.victorqueiroga.sigi.core.notification",
        "com.victorqueiroga.sigi.core.configuracao", "com.victorqueiroga.sigi.core.audit"})
@EnableJpaRepositories(basePackages = {"com.victorqueiroga.sigi.notificacoes", "com.victorqueiroga.sigi.core.group",
        "com.victorqueiroga.sigi.core.storage", "com.victorqueiroga.sigi.core.notification",
        "com.victorqueiroga.sigi.core.configuracao", "com.victorqueiroga.sigi.core.audit"})
@EnableJpaAuditing
public class SigiNotificacoesApplication {

    public static void main(String[] args) {
        SpringApplication.run(SigiNotificacoesApplication.class, args);
    }
}
