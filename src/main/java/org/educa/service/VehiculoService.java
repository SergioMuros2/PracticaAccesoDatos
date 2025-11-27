package org.educa.service;

import org.educa.dao.VehiculoDAO;
import org.educa.dao.VehiculoDAOImpl;
import org.educa.entity.SucursalEntity;
import org.educa.entity.VehiculoEntity;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VehiculoService {
    private final VehiculoDAO vehiculoDAO = new VehiculoDAOImpl();
    private final CategoriaService categoriaService = new CategoriaService();
    private final SucursalService sucursalService = new SucursalService();

    /**
     * Metodo para buscar por sucursal su lista de vehiculos
     *
     * @param sucursal donde buscaremos los vehiculos
     * @return lista de {@link VehiculoEntity}
     * @throws SQLException excepcion de sql
     */
    public List<VehiculoEntity> findBySucursal(SucursalEntity sucursal) throws SQLException {
        List<VehiculoEntity> vehiculos = vehiculoDAO.findBySucursal(sucursal);
        List<VehiculoEntity> vehiculosCargados = new ArrayList<>();
        for (VehiculoEntity vehiculo : vehiculos) {
            vehiculo.setCategoria(categoriaService.findById(vehiculo.getCategoria().getIdCategoria()));
            for (SucursalEntity s : sucursalService.findAll()) {
                if (vehiculo.getSucursal().getIdSucursal() == s.getIdSucursal()) {
                    vehiculo.setSucursal(s);
                }
            }
            vehiculosCargados.add(vehiculo);
        }
        return vehiculosCargados;
    }

    /**
     * metodo para calcular el precio por dia segun el vehiculo
     *
     * @param vehiculo para conocer su precio por dia
     * @return BigDecimal del precio por dia
     */
    public BigDecimal getPrecioPorDia(VehiculoEntity vehiculo) {
        BigDecimal precioPorDia = BigDecimal.ZERO;
        if (vehiculo.getCategoria().getNombre().equalsIgnoreCase("M")) {
            precioPorDia = precioPorDia.add(BigDecimal.valueOf(10));
        } else if (vehiculo.getCategoria().getNombre().equalsIgnoreCase("E")) {
            precioPorDia = precioPorDia.add(BigDecimal.valueOf(20));
        } else if (vehiculo.getCategoria().getNombre().equalsIgnoreCase("C")) {
            precioPorDia = precioPorDia.add(BigDecimal.valueOf(70));
        } else if (vehiculo.getCategoria().getNombre().equalsIgnoreCase("S")) {
            precioPorDia = precioPorDia.add(BigDecimal.valueOf(120));
        } else if (vehiculo.getCategoria().getNombre().equalsIgnoreCase("P")) {
            precioPorDia = precioPorDia.add(BigDecimal.valueOf(200));
        } else {
            throw new IllegalArgumentException("Precio por dia invalido");
        }
        return precioPorDia;
    }

    /**
     * Metodo para buscar vehiculo por su id
     *
     * @param idVehiculo para buscar su vehiculo
     * @return {@link VehiculoEntity}
     * @throws SQLException excepcion de java
     */
    public VehiculoEntity findById(Integer idVehiculo) throws SQLException {
        VehiculoEntity vehiculoEntity = vehiculoDAO.findById(idVehiculo);
        vehiculoEntity.setCategoria(categoriaService.findById(
                vehiculoEntity.getCategoria().getIdCategoria()));
        for (SucursalEntity s : sucursalService.findAll()) {
            if (vehiculoEntity.getSucursal().getIdSucursal() == s.getIdSucursal()) {
                vehiculoEntity.setSucursal(s);
            }
        }
        return vehiculoEntity;
    }
}
