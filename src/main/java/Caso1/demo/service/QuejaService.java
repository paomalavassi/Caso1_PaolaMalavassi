package Caso1.demo.service;

import Caso1.demo.domain.Queja;
import java.util.List;

public interface QuejaService {
    List<Queja> obtenerTodas();
    Queja guardar(Queja queja);
}
