package pb.gov.der.sigi.notificacoes.controller;

import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pb.gov.der.sigi.core.exception.ApiException;
import pb.gov.der.sigi.core.security.CurrentUser;
import pb.gov.der.sigi.core.security.SecurityUtils;
import pb.gov.der.sigi.notificacoes.dto.NotificacaoPreferenciaRequest;
import pb.gov.der.sigi.notificacoes.dto.NotificacaoPreferenciaResponse;
import pb.gov.der.sigi.notificacoes.service.NotificacaoPreferenciaService;

/** Preferências de notificação do usuário autenticado (hub). */
@RestController
@RequestMapping("/api/v1/notificacoes/preferencias")
public class NotificacaoPreferenciaController {

    private final NotificacaoPreferenciaService service;

    public NotificacaoPreferenciaController(NotificacaoPreferenciaService service) {
        this.service = service;
    }

    @GetMapping
    public NotificacaoPreferenciaResponse obter() {
        return service.obter(usuarioId());
    }

    @PutMapping
    public NotificacaoPreferenciaResponse salvar(
            @RequestBody NotificacaoPreferenciaRequest request) {
        return service.salvar(usuarioId(), request);
    }

    private UUID usuarioId() {
        CurrentUser usuario = SecurityUtils.requireUser();
        String subject = usuario.subject();
        try {
            return UUID.fromString(subject);
        } catch (RuntimeException e) {
            throw ApiException.badRequest("USUARIO_INVALIDO",
                    "Usuário autenticado sem identificador válido.");
        }
    }
}
