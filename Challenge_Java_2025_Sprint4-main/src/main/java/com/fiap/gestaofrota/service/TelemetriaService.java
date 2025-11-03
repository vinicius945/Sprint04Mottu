package com.fiap.gestaofrota.service;

import com.fiap.gestaofrota.entity.TelemetriaEntity;
import com.fiap.gestaofrota.repository.TelemetriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TelemetriaService {
    private final TelemetriaRepository repository;

    public TelemetriaService(TelemetriaRepository repository) {
        this.repository = repository;
    }

    public TelemetriaEntity save(TelemetriaEntity t) {
        // Aqui você pode adicionar validações ou regras de alerta
        // ex: if (t.getDistancia() < 20) { ... }
        return repository.save(t);
    }

    public List<TelemetriaEntity> findAll() {
        return repository.findTop100ByOrderByIdDesc();
    }

    public List<TelemetriaEntity> findByDispositivo(String dispositivo) {
        return repository.findTop50ByDispositivoOrderByIdDesc(dispositivo);
    }
}
