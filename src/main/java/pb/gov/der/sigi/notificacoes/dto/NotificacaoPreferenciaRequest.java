package pb.gov.der.sigi.notificacoes.dto;

import java.time.LocalTime;

import pb.gov.der.sigi.notificacoes.entity.NotificacaoPreferencia;

/** Atualização parcial das preferências de notificação do usuário. */
public record NotificacaoPreferenciaRequest(
        Boolean pushAtivo,
        Boolean quietHoursAtivo,
        LocalTime quietInicio,
        LocalTime quietFim,
        Boolean digestAtivo,
        LocalTime digestHora,
        NotificacaoPreferencia.FrequenciaDigest digestFrequencia) {
}
