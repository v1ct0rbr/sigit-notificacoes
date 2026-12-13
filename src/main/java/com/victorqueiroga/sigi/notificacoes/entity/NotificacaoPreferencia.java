package com.victorqueiroga.sigi.notificacoes.entity;

import java.time.Instant;
import java.time.LocalTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Preferências de notificação do usuário no hub (inbox/push/digest).
 * A chave é o subject do Keycloak (mesmo id de {@code app_user} e
 * {@code notificacao.destinatario_id}). Não existe preferência global/grupo.
 */
@Entity
@Table(name = "notificacao_preferencia")
@Getter
@Setter
public class NotificacaoPreferencia {

    public enum FrequenciaDigest {
        DIARIO, SEMANAL
    }

    @Id
    @Column(name = "usuario_id", nullable = false, updatable = false)
    private UUID usuarioId;

    @Column(name = "push_ativo", nullable = false)
    private boolean pushAtivo = true;

    @Column(name = "quiet_hours_ativo", nullable = false)
    private boolean quietHoursAtivo = false;

    @Column(name = "quiet_inicio", nullable = false)
    private LocalTime quietInicio = LocalTime.of(22, 0);

    @Column(name = "quiet_fim", nullable = false)
    private LocalTime quietFim = LocalTime.of(7, 0);

    @Column(name = "digest_ativo", nullable = false)
    private boolean digestAtivo = false;

    @Column(name = "digest_hora", nullable = false)
    private LocalTime digestHora = LocalTime.of(8, 0);

    @Enumerated(EnumType.STRING)
    @Column(name = "digest_frequencia", nullable = false, length = 16)
    private FrequenciaDigest digestFrequencia = FrequenciaDigest.DIARIO;

    @Column(name = "ultimo_digest_em")
    private Instant ultimoDigestEm;

    @Column(name = "atualizado_em", nullable = false)
    private Instant atualizadoEm;

    @PrePersist
    void prePersist() {
        atualizadoEm = Instant.now();
    }

    @PreUpdate
    void preUpdate() {
        atualizadoEm = Instant.now();
    }
}
