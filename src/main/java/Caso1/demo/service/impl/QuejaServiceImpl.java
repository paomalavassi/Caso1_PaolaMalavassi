package Caso1.demo.service.impl;

import Caso1.demo.domain.Queja;
import Caso1.demo.repository.QuejaRepository;
import Caso1.demo.service.QuejaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class QuejaServiceImpl implements QuejaService {
    
    private final QuejaRepository quejaRepository;
    
    public QuejaServiceImpl(QuejaRepository quejaRepository) {
        this.quejaRepository = quejaRepository;
    }
    
    @Override
    public List<Queja> obtenerTodas() {
        return quejaRepository.findAll();
    }
    
    @Override
    public Queja guardar(Queja queja) {
        return quejaRepository.save(queja);
    }
}
