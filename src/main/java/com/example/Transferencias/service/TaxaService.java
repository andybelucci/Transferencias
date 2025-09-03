package com.example.Transferencias.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.springframework.stereotype.Service;

@Service
public class TaxaService {

    public BigDecimal calcularTaxa(LocalDate agendamento, LocalDate transferencia, BigDecimal valor) {
        long dias = ChronoUnit.DAYS.between(agendamento, transferencia);

        if (dias == 0)
            return valor.multiply(BigDecimal.valueOf(0.025)).add(BigDecimal.valueOf(3));
        if (dias >= 1 && dias <= 10)
            return BigDecimal.valueOf(12);
        if (dias >= 11 && dias <= 20)
            return valor.multiply(BigDecimal.valueOf(0.082));
        if (dias >= 21 && dias <= 30)
            return valor.multiply(BigDecimal.valueOf(0.069));
        if (dias >= 31 && dias <= 40)
            return valor.multiply(BigDecimal.valueOf(0.047));
        if (dias >= 41 && dias <= 50)
            return valor.multiply(BigDecimal.valueOf(0.017));

        throw new IllegalArgumentException("Prazo de transferência inválido, transferência não permitida!");
    }
}
