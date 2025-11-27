package org.educa.dao;

import org.educa.entity.SucursalEntity;
import org.educa.entity.VehiculoEntity;

import java.util.List;

public interface VehiculoDAO {
    /**
     * Metodo para buscar {@link VehiculoEntity} por id
     *
     * @param idVehiculo para buscar el vehiculo
     * @return {@link VehiculoEntity}
     */
    VehiculoEntity findById(Integer idVehiculo);

    /**
     * Metodo para buscar vehiculos por sucursal
     *
     * @param sucursal para buscar sus vehiculos
     * @return List{@link VehiculoEntity}
     */
    List<VehiculoEntity> findBySucursal(SucursalEntity sucursal);
}
