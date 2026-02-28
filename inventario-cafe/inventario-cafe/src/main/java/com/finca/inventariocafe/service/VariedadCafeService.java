package com.finca.inventariocafe.service;

import com.finca.inventariocafe.entity.VariedadCafe;
import com.finca.inventariocafe.exception.VariedadCafeException;
import com.finca.inventariocafe.repository.VariedadCafeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VariedadCafeService {

    private final VariedadCafeRepository variedadCafeRepository;

    public VariedadCafeService(VariedadCafeRepository variedadCafeRepository) {
        this.variedadCafeRepository = variedadCafeRepository;
    }

    public VariedadCafe guardarVariedad(VariedadCafe variedadCafe) {

        if (variedadCafe.getNombre() == null || variedadCafe.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre de la variedad no puede estar vacio");
        }

        if (variedadCafe.getOrigen() == null || variedadCafe.getOrigen().isBlank()) {
            throw new IllegalArgumentException("El origen de la variedad no puede estar vacio");
        }

        if (variedadCafe.getAltitudOptima() == null ||
                variedadCafe.getAltitudOptima() < 500 ||
                variedadCafe.getAltitudOptima() > 3000) {
            throw new IllegalArgumentException(
                    "La altitud optima debe estar entre 500 y 3000 msnm. " +
                            "Valor recibido: " + variedadCafe.getAltitudOptima()
            );
        }

        if (variedadCafeRepository.existsByNombre(variedadCafe.getNombre())) {
            throw new IllegalArgumentException(
                    "Ya existe una variedad registrada con el nombre: '" +
                            variedadCafe.getNombre() + "'"
            );
        }
        return variedadCafeRepository.save(variedadCafe);
    }

    public List<VariedadCafe> obtenerTodas() {
        return variedadCafeRepository.findAll();
    }

    public VariedadCafe buscarPorId(Long id) {
        return variedadCafeRepository.findById(id)
                .orElseThrow(() -> new VariedadCafeException(
                        "No se encontro ninguna variedad de cafe con el ID: " + id
                ));
    }

    public VariedadCafe buscarPorNombre(String nombre) {
        return variedadCafeRepository.findByNombre(nombre)
                .orElseThrow(() -> new VariedadCafeException(
                        "No se encontro ninguna variedad de cafe con el nombre: '" + nombre + "'"
                ));
    }

    public void eliminarVariedad(Long id) {
        VariedadCafe variedad = buscarPorId(id);
        variedadCafeRepository.delete(variedad);
    }
}