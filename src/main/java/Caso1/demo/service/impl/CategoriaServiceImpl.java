package Caso1.demo.service.impl;

import Caso1.demo.domain.Categoria;
import Caso1.demo.repository.CategoriaRepository;
import Caso1.demo.service.CategoriaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CategoriaServiceImpl implements CategoriaService {
    
    private final CategoriaRepository categoriaRepository;
    
    public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }
    
    @Override
    public List<Categoria> obtenerTodas() {
        return categoriaRepository.findAll();
    }
    
    @Override
    public Optional<Categoria> obtenerPorId(Long id) {
        return categoriaRepository.findById(id);
    }
    
    @Override
    public Categoria guardar(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }
    
    @Override
    public void eliminar(Long id) {
        categoriaRepository.deleteById(id);
    }
}
