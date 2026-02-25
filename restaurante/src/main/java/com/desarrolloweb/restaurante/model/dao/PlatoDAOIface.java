package com.desarrolloweb.restaurante.model.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.desarrolloweb.restaurante.model.entity.Plato;

@Repository
public interface PlatoDAOIface extends JpaRepository<Plato, Long> {

    @Query("select p from Plato p where p.descripcion like %?1%")
    public List<Plato> buscarPorDescripcion(String term);

    public List<Plato> findByDescripcionContaining(String term);

    
}