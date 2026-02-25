package com.desarrolloweb.restaurante.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.desarrolloweb.restaurante.model.dao.PedidoDAOIface;
import com.desarrolloweb.restaurante.model.dao.PlatoDAOIface;
import com.desarrolloweb.restaurante.model.entity.Pedido;
import com.desarrolloweb.restaurante.model.entity.Plato;

import jakarta.transaction.Transactional;

@Service
public class RestauranteService implements RestauranteServiceIface {

    private final PedidoDAOIface pedidoDAO;
    private final PlatoDAOIface platoDAO;

    public RestauranteService(PedidoDAOIface pedidoDAO, PlatoDAOIface platoDAO) {
        this.pedidoDAO = pedidoDAO;
        this.platoDAO = platoDAO;

    
    }

    @Override
    @Transactional
    public Pedido registrarPedido(Pedido pedido) {
        if (!verificarDisponibilidadPlato(pedido.getPlato().getId())) {
            throw new IllegalArgumentException("El plato no está disponible.");
        }
        
        return pedidoDAO.save(pedido);
    }

    @Override
    @Transactional
    public boolean verificarDisponibilidadPlato(Long platoId) {
        return platoDAO.findById(platoId)
                       .map(Plato::isDisponible)
                       .orElse(false);
    }

    @Override
    @Transactional
    public List<Pedido> listarPedidos() {
        return pedidoDAO.findAll();
    }

    @Override
    @Transactional
    public void eliminarPedido(Long pedidoId) {
        pedidoDAO.deleteById(pedidoId);
    }

    @Override
    @Transactional
    public List<Plato> listarPlatosDisponibles() {
        return platoDAO.findByDescripcionContaining("disponible");
    }
}


