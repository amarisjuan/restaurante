package com.desarrolloweb.restaurante.model.service;

import java.util.List;

import com.desarrolloweb.restaurante.model.entity.Pedido;
import com.desarrolloweb.restaurante.model.entity.Plato;

public interface RestauranteServiceIface {
    // Registrar un nuevo pedido
    Pedido registrarPedido(Pedido pedido);
    

    // Verificar si un plato está disponible
    boolean verificarDisponibilidadPlato(Long platoId);

    // Listar todos los pedidos
    List<Pedido> listarPedidos();

    
    void eliminarPedido(Long pedidoId);

    
     List <Plato> listarPlatosDisponibles();


    
}

