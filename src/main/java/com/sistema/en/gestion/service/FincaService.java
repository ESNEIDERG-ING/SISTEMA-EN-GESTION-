package com.sistema.en.gestion.service;

import com.sistema.en.gestion.model.Agricultor;
import com.sistema.en.gestion.model.Finca;
import com.sistema.en.gestion.repository.AgricultorRepository;
import com.sistema.en.gestion.repository.FincaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class FincaService {
    private final FincaRepository fincas;
    private final AgricultorRepository agricultores;

    public FincaService(FincaRepository fincas, AgricultorRepository agricultores) {
        this.fincas = fincas;
        this.agricultores = agricultores;
    }

    public Finca registrar(Long agricultorId, Finca finca) {
        Agricultor agricultor = agricultores.findById(agricultorId)
                .orElseThrow(() -> new NotFoundException("No se encontró el agricultor: " + agricultorId));
        finca.setAgricultor(agricultor);
        return fincas.save(finca);
    }

    @Transactional(readOnly = true)
    public List<Finca> listarPorAgricultor(Long agricultorId) {
        return fincas.findByAgricultorId(agricultorId);
    }
}
