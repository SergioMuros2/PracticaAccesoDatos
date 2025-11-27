package org.educa.dao;

import org.educa.entity.CategoriaEntity;
import org.educa.entity.SucursalEntity;
import org.educa.entity.VehiculoEntity;
import org.educa.pool.ConnectionPool;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAOImpl implements VehiculoDAO {
    /**
     * Metodo para buscar vehiculo por id
     *
     * @param idVehiculo para buscar el vehiculo
     * @return {@link VehiculoEntity}
     */
    @Override
    public VehiculoEntity findById(Integer idVehiculo) {
        String sql = "SELECT * FROM vehiculo WHERE id_vehiculo=?";
        VehiculoEntity vehiculoEntity = new VehiculoEntity();
        try (Connection connection = ConnectionPool.getDataSource().getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);) {
            ps.setInt(1, idVehiculo);
            try (ResultSet rs = ps.executeQuery();) {
                if (rs.next()) {
                    find(vehiculoEntity, rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return vehiculoEntity;
    }

    /**
     * Metodo auxiliar para cargar un {@link VehiculoEntity}
     * a traves de un ResultSet
     *
     * @param vehiculoEntity que vamos a cargar
     * @param rs             resulset de cada metodo
     * @throws SQLException excepcion de sql
     */
    private void find(VehiculoEntity vehiculoEntity, ResultSet rs) throws SQLException {
        CategoriaEntity categoriaEntity = new CategoriaEntity();
        SucursalEntity sucursalEntity = new SucursalEntity();
        vehiculoEntity.setIdVehiculo(rs.getInt(1));
        vehiculoEntity.setMatricula(rs.getString(2));
        vehiculoEntity.setBastidor(rs.getString(3));
        vehiculoEntity.setMarca(rs.getString(4));
        vehiculoEntity.setModelo(rs.getString(5));
        vehiculoEntity.setColor(rs.getString(6));
        vehiculoEntity.setAnio(rs.getInt(7));
        categoriaEntity.setIdCategoria(rs.getInt(8));
        vehiculoEntity.setCategoria(categoriaEntity);
        sucursalEntity.setIdSucursal(rs.getInt(9));
        vehiculoEntity.setSucursal(sucursalEntity);
        vehiculoEntity.setIdComb(rs.getInt(10));
    }

    /**
     * Metodo para conseguir los vehiculos
     * de una sucursal
     *
     * @param sucursal para buscar sus vehiculos
     * @return List{@link VehiculoEntity}
     */
    @Override
    public List<VehiculoEntity> findBySucursal(SucursalEntity sucursal) {
        List<VehiculoEntity> vehiculos = new ArrayList<>();
        String sql = "SELECT * FROM vehiculo WHERE id_sucursal=?";
        try (Connection connection = ConnectionPool.getDataSource().getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);) {
            ps.setInt(1, sucursal.getIdSucursal());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    VehiculoEntity vehiculoEntity = new VehiculoEntity();
                    find(vehiculoEntity, rs);
                    vehiculos.add(vehiculoEntity);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return vehiculos;
    }
}
