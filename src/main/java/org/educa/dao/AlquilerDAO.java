package org.educa.dao;

import org.educa.entity.AlquilerEntity;
import org.educa.entity.ClienteEntity;

import java.util.List;

public interface AlquilerDAO {
    /**
     * Metodo para buscar alquileres de un
     * cliente
     *
     * @param cliente al cual buscaremos sus
     *                alquileres
     * @return List{@link AlquilerEntity}
     */
    List<AlquilerEntity> findByCliente(ClienteEntity cliente);

    /**
     * Metodo para guardar un alquiler
     *
     * @param alquiler que vamos a guardar
     */
    void save(AlquilerEntity alquiler);
}
