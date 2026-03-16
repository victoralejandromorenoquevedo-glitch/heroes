package com.proyecto.heroe.service;

import com.proyecto.heroe.exception.DuplicadoException;
import com.proyecto.heroe.exception.NoEncontradoException;
import com.proyecto.heroe.exception.OperacionNoPermitidaException;
import com.proyecto.heroe.model.Franquicia;
import com.proyecto.heroe.model.Heroe;
import com.proyecto.heroe.repository.HeroeRepositoryImpl;
import java.util.List;

public class HeroeServiceImpl implements HeroeService{
    HeroeRepositoryImpl heroeRepositoryImpl;
    @Override
    public void registrarHeroe(Heroe heroe) {
        if (heroe == null || heroe.getFranquicia() == null || heroe.getNombre().isBlank() || heroe.getId() == null || heroe.getPoder() == null) {
            throw new IllegalArgumentException("ERROR: los datos del heroe no son validos");

        }else if(heroeRepositoryImpl.listAll().contains(heroe)){
            throw new DuplicadoException("ERROR: este heroe ya esta registrado");
        }else{
            heroeRepositoryImpl.insertarHeroe(heroe);
        }
    }

    @Override
    public List<Heroe> listarHeroes() {
        if (heroeRepositoryImpl.listAll().isEmpty()) {
            throw new NoEncontradoException("ERROR: no hay ningun heroe registrado");
        }else{
            return heroeRepositoryImpl.listAll();
        }
    }

    @Override
    public List<Heroe> listarPorFranquicia(Franquicia franquicia) {
        if(franquicia == null){
            throw new IllegalArgumentException("ERROR: esta franquicia es invalida");
        }else if(heroeRepositoryImpl.listarHeroesPorFranquicia(franquicia).isEmpty()){
            throw new NoEncontradoException("ERROR: no hay ningun heroe registrado en esta franquicia");
        }else{
            return heroeRepositoryImpl.listarHeroesPorFranquicia(franquicia);
        }
    }
}
