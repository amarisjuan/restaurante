package com.desarrolloweb.restaurante.model.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.desarrolloweb.restaurante.model.entity.Pedido;

@Repository
public interface  PedidoDAOIface extends  JpaRepository <Pedido, Long> {
    
}
