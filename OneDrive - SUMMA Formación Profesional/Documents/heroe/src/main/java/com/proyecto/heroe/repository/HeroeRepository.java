package com.proyecto.heroe.repository;

import com.proyecto.heroe.model.Franquicia;
import com.proyecto.heroe.model.Heroe;

import java.util.List;
import java.util.Optional;

public interface HeroeRepository {
    List<Heroe> listAll();
    List<Heroe> listarHeroesPorFranquicia(Franquicia franquicia);
    void insertarHeroe(Heroe heroe);
}
