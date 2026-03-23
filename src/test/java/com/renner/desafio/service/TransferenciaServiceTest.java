package com.renner.desafio.service;

import com.renner.desafio.dto.TransferenciaDTO;
import com.renner.desafio.exception.BusinessException;
import com.renner.desafio.model.Conta;
import com.renner.desafio.repository.ContaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransferenciaServiceTest {

    @Mock
    private ContaRepository contaRepository;

    @Mock
    private NotificacaoService notificacaoService;

    @InjectMocks
    private TransferenciaService transferenciaService;

    private Conta contaOrigem;
    private Conta contaDestino;

    @BeforeEach
    void setUp() {
        contaOrigem = Conta.builder()
                .id(1L)
                .nome("João")
                .saldo(new BigDecimal("100.00"))
                .dataNascimento(LocalDate.of(1990, 1, 1))
                .dataAdmissao(LocalDate.of(2020, 1, 1))
                .build();

        contaDestino = Conta.builder()
                .id(2L)
                .nome("Maria")
                .saldo(new BigDecimal("50.00"))
                .dataNascimento(LocalDate.of(1995, 5, 15))
                .dataAdmissao(LocalDate.of(2021, 6, 1))
                .build();
    }

    @Test
    @DisplayName("Deve realizar transferência com sucesso")
    void deveRealizarTransferenciaComSucesso() {
        TransferenciaDTO dto = new TransferenciaDTO(1L, 2L, new BigDecimal("30.00"));

        when(contaRepository.findById(1L)).thenReturn(Optional.of(contaOrigem));
        when(contaRepository.findById(2L)).thenReturn(Optional.of(contaDestino));

        transferenciaService.transferir(dto);

        assertEquals(new BigDecimal("70.00"), contaOrigem.getSaldo());
        assertEquals(new BigDecimal("80.00"), contaDestino.getSaldo());

        verify(contaRepository, times(2)).save(any(Conta.class));
        verify(notificacaoService, times(2)).enviarNotificacao(any(Conta.class), anyString());
    }

    @Test
    @DisplayName("Deve lançar exceção quando saldo for insuficiente")
    void deveLancarExcecaoQuandoSaldoInsuficiente() {
        TransferenciaDTO dto = new TransferenciaDTO(1L, 2L, new BigDecimal("150.00"));

        when(contaRepository.findById(1L)).thenReturn(Optional.of(contaOrigem));
        when(contaRepository.findById(2L)).thenReturn(Optional.of(contaDestino));

        assertThrows(BusinessException.class, () -> transferenciaService.transferir(dto));

        verify(contaRepository, never()).save(any(Conta.class));
    }
}
