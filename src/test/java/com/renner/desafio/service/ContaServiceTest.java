package com.renner.desafio.service;

import com.renner.desafio.dto.CalculoResponseDTO;
import com.renner.desafio.exception.BusinessException;
import com.renner.desafio.model.Conta;
import com.renner.desafio.repository.ContaRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ContaServiceTest {

    @Mock
    private ContaRepository contaRepository;

    @InjectMocks
    private ContaService contaService;

    @Test
    @DisplayName("Deve calcular idade e salário corretamente")
    void deveCalcularIdadeESalarioCorretamente() {
        // Dados fixos para o teste
        LocalDate nascimento = LocalDate.now().minusYears(30);
        LocalDate admissao = LocalDate.now().minusMonths(12);
        
        Conta conta = Conta.builder()
                .id(1L)
                .nome("Teste")
                .dataNascimento(nascimento)
                .dataAdmissao(admissao)
                .build();

        when(contaRepository.findById(1L)).thenReturn(Optional.of(conta));

        CalculoResponseDTO result = contaService.calcularInformacoes(1L);

        assertNotNull(result);
        assertEquals(30, result.getIdadeAnos());
        assertEquals(12, result.getTempoServicoMeses());
        // Salário: 2000 + (100 * 12) = 3200
        assertEquals(new BigDecimal("3200.00"), result.getSalarioCalculado());
    }

    @Test
    @DisplayName("Deve lançar exceção quando dados de data estiverem nulos (Prevenção de NPE)")
    void deveLancarExcecaoQuandoDatasNulas() {
        Conta conta = Conta.builder()
                .id(1L)
                .nome("Teste")
                .dataNascimento(null) // Simulação de dado inconsistente no banco
                .dataAdmissao(LocalDate.now())
                .build();

        when(contaRepository.findById(1L)).thenReturn(Optional.of(conta));

        BusinessException exception = assertThrows(BusinessException.class, () -> {
            contaService.calcularInformacoes(1L);
        });

        assertEquals("Dados de nascimento ou admissão incompletos para esta conta.", exception.getMessage());
    }
}
