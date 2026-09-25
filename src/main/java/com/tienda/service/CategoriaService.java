package com.tienda.service;

import com.tienda.domain.Categoria;
import com.tienda.repositorio.CategoriaRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;
    
    @Transactional(readOnly=true)
    public List<Categoria> getCategorias(boolean activo){
        if (activo) {
            return categoriaRepository.findByActivoTrue();
        }else {
            return categoriaRepository.findAll();
        }
    }
}
