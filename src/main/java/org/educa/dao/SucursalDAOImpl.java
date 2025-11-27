package org.educa.dao;

import org.educa.entity.SucursalEntity;
import org.educa.pool.ConnectionPool;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SucursalDAOImpl implements SucursalDAO {
    /**
     * Metodo para buscar todas las sucursales
     *
     * @return {@link SucursalEntity}
     */
    @Override
    public List<SucursalEntity> findAll() {
        List<SucursalEntity> sucursales = new ArrayList<>();
        String sql = "SELECT * FROM sucursal";
        try (Connection connection = ConnectionPool.getDataSource().getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    SucursalEntity sucursal = new SucursalEntity();
                    sucursal.setIdSucursal(rs.getInt(1));
                    sucursal.setCalle(rs.getString(2));
                    sucursal.setCiudad(rs.getString(3));
                    sucursal.setPais(rs.getString(4));
                    sucursal.setCodigoPostal(rs.getString(5));
                    sucursales.add(sucursal);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return sucursales;
    }
}
