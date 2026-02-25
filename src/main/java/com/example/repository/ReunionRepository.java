package com.example.repository;

import com.example.domain.Reunion;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class ReunionRepository {

    private final List<Reunion> reuniones = new ArrayList<>();

    public List<Reunion> getReuniones() {
        return reuniones;
    }
}
