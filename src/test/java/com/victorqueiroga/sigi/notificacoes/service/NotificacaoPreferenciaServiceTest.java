package com.victorqueiroga.sigi.notificacoes.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Instant;
import java.time.LocalTime;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.victorqueiroga.sigi.notificacoes.dto.NotificacaoPreferenciaRequest;
import com.victorqueiroga.sigi.notificacoes.dto.NotificacaoPreferenciaResponse;
import com.victorqueiroga.sigi.notificacoes.entity.NotificacaoPreferencia;
import com.victorqueiroga.sigi.notificacoes.repository.NotificacaoPreferenciaRepository;

@ExtendWith(MockitoExtension.class)
class NotificacaoPreferenciaServiceTest {

    @Mock NotificacaoPreferenciaRepository repository;
    @InjectMocks NotificacaoPreferenciaService service;

    private final UUID usuarioId = UUID.randomUUID();

    @Test
    void obterSemRegistroDevolvePadroesDoUsuario() {
        when(repository.findById(usuarioId)).thenReturn(Optional.empty());

        NotificacaoPreferenciaResponse r = service.obter(usuarioId);

        assertThat(r.pushAtivo()).isTrue();
        assertThat(r.quietHoursAtivo()).isFalse();
        assertThat(r.digestAtivo()).isFalse();
        assertThat(r.digestFrequencia()).isEqualTo(NotificacaoPreferencia.FrequenciaDigest.DIARIO);
        assertThat(r.quietInicio()).isEqualTo(LocalTime.of(22, 0));
        assertThat(r.quietFim()).isEqualTo(LocalTime.of(7, 0));
    }

    @Test
    void salvarAtualizaSomenteCamposInformados() {
        when(repository.findById(usuarioId)).thenReturn(Optional.empty());
        when(repository.save(any(NotificacaoPreferencia.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        NotificacaoPreferenciaResponse r = service.salvar(usuarioId,
                new NotificacaoPreferenciaRequest(
                        false, true, LocalTime.of(21, 30), LocalTime.of(6, 15),
                        true, LocalTime.of(9, 0),
                        NotificacaoPreferencia.FrequenciaDigest.SEMANAL));

        assertThat(r.pushAtivo()).isFalse();
        assertThat(r.quietHoursAtivo()).isTrue();
        assertThat(r.quietInicio()).isEqualTo(LocalTime.of(21, 30));
        assertThat(r.quietFim()).isEqualTo(LocalTime.of(6, 15));
        assertThat(r.digestAtivo()).isTrue();
        assertThat(r.digestHora()).isEqualTo(LocalTime.of(9, 0));
        assertThat(r.digestFrequencia()).isEqualTo(NotificacaoPreferencia.FrequenciaDigest.SEMANAL);
    }

    @Test
    void marcarDigestEnviadoGravaUltimoEnvio() {
        NotificacaoPreferencia p = new NotificacaoPreferencia();
        p.setUsuarioId(usuarioId);
        when(repository.findById(usuarioId)).thenReturn(Optional.of(p));

        Instant agora = Instant.now();
        service.marcarDigestEnviado(usuarioId, agora);

        assertThat(p.getUltimoDigestEm()).isEqualTo(agora);
        verify(repository).save(p);
    }
}
