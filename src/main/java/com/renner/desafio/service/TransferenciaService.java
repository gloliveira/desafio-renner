package com.renner.desafio.service;

import com.renner.desafio.dto.TransferenciaDTO;
import com.renner.desafio.exception.BusinessException;
import com.renner.desafio.model.Conta;
import com.renner.desafio.repository.ContaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class TransferenciaService {

    private final ContaRepository contaRepository;
    private final NotificacaoService notificacaoService;

    @Transactional
    public void transferir(TransferenciaDTO transferencia) {
        if (transferencia.getIdOrigem().equals(transferencia.getIdDestino())) {
            throw new BusinessException("A conta de origem não pode ser igual à conta de destino.");
        }

        Conta origem = contaRepository.findById(transferencia.getIdOrigem())
                .orElseThrow(() -> new BusinessException("Conta de origem não encontrada."));

        Conta destino = contaRepository.findById(transferencia.getIdDestino())
                .orElseThrow(() -> new BusinessException("Conta de destino não encontrada."));

        if (origem.getSaldo().compareTo(transferencia.getValor()) < 0) {
            throw new BusinessException("Saldo insuficiente para realizar a transferência.");
        }

        origem.setSaldo(origem.getSaldo().subtract(transferencia.getValor()));
        destino.setSaldo(destino.getSaldo().add(transferencia.getValor()));

        contaRepository.save(origem);
        contaRepository.save(destino);

        log.info("Transferência de {} realizada de {} para {}", 
                 transferencia.getValor(), origem.getNome(), destino.getNome());

        notificacaoService.enviarNotificacao(origem, "Transferência realizada com sucesso.");
        notificacaoService.enviarNotificacao(destino, "Você recebeu uma transferência.");
    }
}
