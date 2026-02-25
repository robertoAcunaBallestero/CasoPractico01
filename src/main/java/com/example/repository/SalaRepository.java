package com.example.repository;

import com.example.domain.Sala;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class SalaRepository {

    private final List<Sala> salas = new ArrayList<>();

    public List<Sala> getSalas() {
        return salas;
    }
}
