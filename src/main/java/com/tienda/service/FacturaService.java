package com.tienda.service;

import com.tienda.domain.Factura;
import com.tienda.repositorio.FacturaRepository;
import java.util.NoSuchElementException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class FacturaService {
   
    private final FacturaRepository facturaRepository;
        
    @Transactional(readOnly = true) // Solo lectura, mejor rendimiento
    public Factura getFacturaConVentas(Integer idFactura) {
        
        // 1. Llamar al método del repositorio que usa FETCH JOIN
        // El .orElseThrow lanza una excepción si el Optional está vacío
        return facturaRepository.findByIdFacturaConDetalle(idFactura)
                .orElseThrow(() -> new NoSuchElementException("Factura con ID " + idFactura + " no encontrada."));
        
        // El resultado es una Factura con todas las relaciones (usuario, ventas, producto) 
        // ya inicializadas, lista para ser usada en el Controller y la vista Thymeleaf.
    }
}