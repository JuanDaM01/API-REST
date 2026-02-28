package com.finca.inventariocafe.controller;

import com.finca.inventariocafe.entity.VariedadCafe;
import com.finca.inventariocafe.service.VariedadCafeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cafes")
public class VariedadCafeController {

    private final VariedadCafeService variedadCafeService;

    public VariedadCafeController(VariedadCafeService variedadCafeService) {
        this.variedadCafeService = variedadCafeService;
    }

    @PostMapping
    public ResponseEntity<VariedadCafe> crearVariedad(@RequestBody VariedadCafe variedadCafe) {
        VariedadCafe nueva = variedadCafeService.guardarVariedad(variedadCafe);
        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }

    @GetMapping
    public ResponseEntity<List<VariedadCafe>> obtenerTodos() {
        return ResponseEntity.ok(variedadCafeService.obtenerTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VariedadCafe> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(variedadCafeService.buscarPorId(id));
    }

    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<VariedadCafe> buscarPorNombre(@PathVariable String nombre) {
        return ResponseEntity.ok(variedadCafeService.buscarPorNombre(nombre));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        variedadCafeService.eliminarVariedad(id);
        return ResponseEntity.noContent().build();
    }
}