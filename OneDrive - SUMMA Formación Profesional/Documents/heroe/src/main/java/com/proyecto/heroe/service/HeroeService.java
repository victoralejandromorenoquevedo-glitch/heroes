package com.proyecto.heroe.service;

import com.proyecto.heroe.model.Franquicia;
import com.proyecto.heroe.model.Heroe;

import java.util.List;

public interface HeroeService {
    void registrarHeroe(Heroe heroe);
    List<Heroe> listarHeroes();
    List<Heroe> listarPorFranquicia(Franquicia franquicia);
}
