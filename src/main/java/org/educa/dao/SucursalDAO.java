package org.educa.dao;

import org.educa.entity.SucursalEntity;

import java.util.List;

public interface SucursalDAO {
    /**
     * Metodo para conseguir todas las sucursales
     *
     * @return List {@link SucursalEntity}
     */
    List<SucursalEntity> findAll();
}
