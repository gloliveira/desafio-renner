package com.renner.desafio.service;

import com.renner.desafio.model.Conta;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NotificacaoService {

    public void enviarNotificacao(Conta conta, String mensagem) {
        log.info("Enviando notificação para o cliente {}: {}", conta.getNome(), mensagem);
    }
}
