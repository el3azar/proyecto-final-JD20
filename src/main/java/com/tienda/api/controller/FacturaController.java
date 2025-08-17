package com.tienda.api.controller;

import com.tienda.api.dto.RequestFacturaDTO;
import com.tienda.api.dto.ResponseFacturaDTO;
import com.tienda.api.service.FacturaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/facturas")
public class FacturaController {

    private final FacturaService facturaService;

    public FacturaController(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    @GetMapping
    public ResponseEntity<List<ResponseFacturaDTO>> findAll() {
        List<ResponseFacturaDTO> facturas = facturaService.findAll();
        return facturas.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(facturas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseFacturaDTO> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(facturaService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ResponseFacturaDTO> save(@Valid @RequestBody RequestFacturaDTO requestFacturaDTO) {
        return new ResponseEntity<>(facturaService.save(requestFacturaDTO), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Integer id) {
        facturaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
