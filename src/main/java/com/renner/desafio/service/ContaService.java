package com.renner.desafio.service;

import com.renner.desafio.dto.CalculoResponseDTO;
import com.renner.desafio.exception.BusinessException;
import com.renner.desafio.model.Conta;
import com.renner.desafio.repository.ContaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContaService {

    private final ContaRepository contaRepository;

    @Transactional
    public Conta cadastrar(Conta conta) {
        return contaRepository.save(conta);
    }

    public List<Conta> listarTodas() {
        return contaRepository.findAll();
    }

    public Conta buscarPorId(Long id) {
        return contaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Conta não encontrada com o ID: " + id));
    }

    public CalculoResponseDTO calcularInformacoes(Long id) {
        Conta conta = buscarPorId(id);
        
        // Garantindo que não haverá NPE mesmo se os dados fossem opcionais no banco
        if (conta.getDataNascimento() == null || conta.getDataAdmissao() == null) {
            throw new BusinessException("Dados de nascimento ou admissão incompletos para esta conta.");
        }

        LocalDate hoje = LocalDate.now();
        
        // Cálculo de Idade
        int idade = Period.between(conta.getDataNascimento(), hoje).getYears();
        
        // Cálculo de Tempo de Serviço em meses
        long mesesServico = ChronoUnit.MONTHS.between(conta.getDataAdmissao(), hoje);
        
        // Regra de Salário fictícia baseada no tempo de serviço:
        // Salário Base (ex: 2000) + (100 * meses de serviço)
        BigDecimal salarioBase = new BigDecimal("2000.00");
        BigDecimal adicionalTempo = new BigDecimal("100.00").multiply(new BigDecimal(mesesServico));
        BigDecimal salarioFinal = salarioBase.add(adicionalTempo);

        return CalculoResponseDTO.builder()
                .nome(conta.getNome())
                .idadeAnos(idade)
                .tempoServicoMeses(mesesServico)
                .salarioCalculado(salarioFinal)
                .build();
    }
}
