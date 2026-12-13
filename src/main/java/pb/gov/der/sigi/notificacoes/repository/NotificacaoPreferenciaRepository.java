package pb.gov.der.sigi.notificacoes.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import pb.gov.der.sigi.notificacoes.entity.NotificacaoPreferencia;

public interface NotificacaoPreferenciaRepository
        extends JpaRepository<NotificacaoPreferencia, UUID> {

    List<NotificacaoPreferencia> findByDigestAtivoTrue();
}
