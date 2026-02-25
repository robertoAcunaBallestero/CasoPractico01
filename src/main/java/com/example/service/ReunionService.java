package com.example.service;

import com.example.domain.Reunion;
import com.example.domain.Sala;
import com.example.repository.ReunionRepository;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

@Service
public class ReunionService {

    private final ReunionRepository reunionRepository;
    private final SalaService salaService;

    private final AtomicLong reunionSeq = new AtomicLong(1);

    public ReunionService(ReunionRepository reunionRepository, SalaService salaService) {
        this.reunionRepository = reunionRepository;
        this.salaService = salaService;
    }

    public List<Reunion> listar() {
        return reunionRepository.getReuniones();
    }

    public Reunion buscarPorId(Long id) {
        if (id == null) return null;

        for (Reunion r : reunionRepository.getReuniones()) {
            if (id.equals(r.getId())) {
                return r;
            }
        }
        return null;
    }


    public boolean guardar(Reunion reunion) {
        Sala sala = salaService.buscarPorId(reunion.getSalaId());
        if (sala == null) return false;

        reunion.setId(reunionSeq.getAndIncrement());
        reunionRepository.getReuniones().add(reunion);
        return true;
    }

    public boolean actualizar(Reunion reunion) {
        Sala sala = salaService.buscarPorId(reunion.getSalaId());
        if (sala == null) return false;

        Reunion actual = buscarPorId(reunion.getId());
        if (actual != null) {
            actual.setTitulo(reunion.getTitulo());
            actual.setFecha(reunion.getFecha());
            actual.setHora(reunion.getHora());
            actual.setSalaId(reunion.getSalaId());
            return true;
        }
        return false;
    }

    public boolean eliminar(Long id) {
        Reunion r = buscarPorId(id);
        if (r != null) {
            reunionRepository.getReuniones().remove(r);
            return true;
        }
        return false;
    }

    public String nombreSala(Long salaId) {
        Sala sala = salaService.buscarPorId(salaId);
        return (sala != null) ? sala.getNombre() : "Sin sala";
    }

    public boolean existeReunionParaSala(Long salaId) {
        for (Reunion r : reunionRepository.getReuniones()) {
            if (salaId != null && salaId.equals(r.getSalaId())) {
                return true;
            }
        }
        return false;
    }
}

