package com.victorqueiroga.sigi.notificacoes.service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.victorqueiroga.sigi.notificacoes.dto.NotificacaoPreferenciaRequest;
import com.victorqueiroga.sigi.notificacoes.dto.NotificacaoPreferenciaResponse;
import com.victorqueiroga.sigi.notificacoes.entity.NotificacaoPreferencia;
import com.victorqueiroga.sigi.notificacoes.repository.NotificacaoPreferenciaRepository;

@Service
public class NotificacaoPreferenciaService {

    private final NotificacaoPreferenciaRepository repository;

    public NotificacaoPreferenciaService(NotificacaoPreferenciaRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public NotificacaoPreferenciaResponse obter(UUID usuarioId) {
        return NotificacaoPreferenciaResponse.of(
                repository.findById(usuarioId).orElseGet(() -> padrao(usuarioId)));
    }

    @Transactional
    public NotificacaoPreferenciaResponse salvar(UUID usuarioId,
                                                 NotificacaoPreferenciaRequest request) {
        NotificacaoPreferencia preferencia = repository.findById(usuarioId)
                .orElseGet(() -> padrao(usuarioId));
        if (request.pushAtivo() != null) preferencia.setPushAtivo(request.pushAtivo());
        if (request.quietHoursAtivo() != null) preferencia.setQuietHoursAtivo(request.quietHoursAtivo());
        if (request.quietInicio() != null) preferencia.setQuietInicio(request.quietInicio());
        if (request.quietFim() != null) preferencia.setQuietFim(request.quietFim());
        if (request.digestAtivo() != null) preferencia.setDigestAtivo(request.digestAtivo());
        if (request.digestHora() != null) preferencia.setDigestHora(request.digestHora());
        if (request.digestFrequencia() != null) preferencia.setDigestFrequencia(request.digestFrequencia());
        return NotificacaoPreferenciaResponse.of(repository.save(preferencia));
    }

    @Transactional(readOnly = true)
    public List<NotificacaoPreferencia> listarParaDigest() {
        return repository.findByDigestAtivoTrue();
    }

    @Transactional
    public void marcarDigestEnviado(UUID usuarioId, Instant quando) {
        repository.findById(usuarioId).ifPresent(preferencia -> {
            preferencia.setUltimoDigestEm(quando);
            repository.save(preferencia);
        });
    }

    private static NotificacaoPreferencia padrao(UUID usuarioId) {
        NotificacaoPreferencia preferencia = new NotificacaoPreferencia();
        preferencia.setUsuarioId(usuarioId);
        return preferencia;
    }
}
