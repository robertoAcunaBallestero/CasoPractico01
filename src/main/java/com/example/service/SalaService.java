package com.example.service;

import com.example.domain.Sala;
import com.example.repository.SalaRepository;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

@Service
public class SalaService {

    private final SalaRepository salaRepository;
    private final AtomicLong salaSeq = new AtomicLong(1);

    public SalaService(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    public List<Sala> listar() {
        return salaRepository.getSalas();
    }

    public Sala buscarPorId(Long id) {
        if (id == null) return null;

        for (Sala s : salaRepository.getSalas()) {
            if (id.equals(s.getId())) {
                return s;
            }
        }
        return null;
    }

  
    public void guardar(Sala sala) {
        sala.setId(salaSeq.getAndIncrement());
        salaRepository.getSalas().add(sala);
    }

    public void actualizar(Sala sala) {
        Sala actual = buscarPorId(sala.getId());
        if (actual != null) {
            actual.setNombre(sala.getNombre());
            actual.setCapacidad(sala.getCapacidad());
        }
    }

    public boolean eliminar(Long id) {
        Sala s = buscarPorId(id);
        if (s != null) {
            salaRepository.getSalas().remove(s);
            return true;
        }
        return false;
    }
}
