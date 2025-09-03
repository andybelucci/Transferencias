package com.example.Transferencias.controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Transferencias.model.Transferencia;
import com.example.Transferencias.repository.TransferenciaRepository;
import com.example.Transferencias.service.TaxaService;

@RestController
@RequestMapping("/transferencias")
public class TransferenciaController {

    @Autowired
    private TransferenciaRepository repository;

    private TaxaService taxaService;

    @PostMapping
    public Transferencia agendar(@RequestBody Transferencia transferencia) {
        transferencia.setDataAgendamento(LocalDate.now());
        BigDecimal taxa = taxaService.calcularTaxa(
                transferencia.getDataAgendamento(),
                transferencia.getDataTransferencia(),
                transferencia.getValor());

        transferencia.setTaxa(taxa);
        return repository.save(transferencia);
    }

    public List<Transferencia> listar() {
        return repository.findAll();
    }

}
