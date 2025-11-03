package com.fiap.gestaofrota.controller;

import com.fiap.gestaofrota.entity.TelemetriaEntity;
import com.fiap.gestaofrota.service.TelemetriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.List;

@Controller  // Mantendo como Controller
@RequestMapping("/telemetria") // URL base para Thymeleaf
public class TelemetriaController {

    private final TelemetriaService service;

    public TelemetriaController(TelemetriaService service) {
        this.service = service;
    }

    // --- API REST --- //
    @PostMapping("/api")
    @ResponseBody
    public ResponseEntity<TelemetriaEntity> receive(@RequestBody TelemetriaEntity telemetria) {
        TelemetriaEntity saved = service.save(telemetria);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping("/api")
    @ResponseBody
    public ResponseEntity<List<TelemetriaEntity>> list() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/api/device/{dispositivo}")
    @ResponseBody
    public ResponseEntity<List<TelemetriaEntity>> listByDevice(@PathVariable String dispositivo) {
        return ResponseEntity.ok(service.findByDispositivo(dispositivo));
    }

    // --- Thymeleaf --- //
    @GetMapping("/lista")
    public String listaThymeleaf(Model model) {
        model.addAttribute("telemetrias", service.findAll());
        return "telemetria/list"; // deve estar em templates/telemetria/list.html
    }
}
