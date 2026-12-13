package pb.gov.der.sigi.notificacoes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "pb.gov.der.sigi")
@EntityScan(basePackages = {"pb.gov.der.sigi.notificacoes", "pb.gov.der.sigi.core.group",
        "pb.gov.der.sigi.core.storage", "pb.gov.der.sigi.core.notification",
        "pb.gov.der.sigi.core.configuracao", "pb.gov.der.sigi.core.audit"})
@EnableJpaRepositories(basePackages = {"pb.gov.der.sigi.notificacoes", "pb.gov.der.sigi.core.group",
        "pb.gov.der.sigi.core.storage", "pb.gov.der.sigi.core.notification",
        "pb.gov.der.sigi.core.configuracao", "pb.gov.der.sigi.core.audit"})
@EnableJpaAuditing
public class SigiNotificacoesApplication {

    public static void main(String[] args) {
        SpringApplication.run(SigiNotificacoesApplication.class, args);
    }
}
