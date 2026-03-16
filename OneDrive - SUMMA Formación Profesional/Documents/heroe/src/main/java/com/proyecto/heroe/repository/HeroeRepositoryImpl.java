package com.proyecto.heroe.repository;

import com.proyecto.heroe.model.Franquicia;
import com.proyecto.heroe.model.Heroe;

import java.util.*;

public class HeroeRepositoryImpl implements HeroeRepository{

    Map<Integer, Heroe> datos = new HashMap<>();

    @Override
    public List<Heroe> listAll() {
        return new ArrayList<>(datos.values());
    }

    @Override
    public List<Heroe> listarHeroesPorFranquicia(Franquicia franquicia) {
        List<Heroe> heroesPorFranquicia = new ArrayList<>();
        for (Heroe heroe: datos.values()){
            if (heroe.getFranquicia().equals(franquicia))
            heroesPorFranquicia.add(heroe);
        }
        return heroesPorFranquicia;
    }

    @Override
    public void insertarHeroe(Heroe heroe) {
        datos.put(heroe.getId(), heroe);
    }
}
