package com.victorqueiroga.sigi.notificacoes.dto;

import java.time.Instant;
import java.time.LocalTime;

import com.victorqueiroga.sigi.notificacoes.entity.NotificacaoPreferencia;

public record NotificacaoPreferenciaResponse(
        boolean pushAtivo,
        boolean quietHoursAtivo,
        LocalTime quietInicio,
        LocalTime quietFim,
        boolean digestAtivo,
        LocalTime digestHora,
        NotificacaoPreferencia.FrequenciaDigest digestFrequencia,
        Instant ultimoDigestEm,
        Instant atualizadoEm) {

    public static NotificacaoPreferenciaResponse of(NotificacaoPreferencia p) {
        return new NotificacaoPreferenciaResponse(
                p.isPushAtivo(),
                p.isQuietHoursAtivo(),
                p.getQuietInicio(),
                p.getQuietFim(),
                p.isDigestAtivo(),
                p.getDigestHora(),
                p.getDigestFrequencia(),
                p.getUltimoDigestEm(),
                p.getAtualizadoEm());
    }
}
