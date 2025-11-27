package org.educa.dao;

import org.educa.entity.AlquilerEntity;
import org.educa.entity.ClienteEntity;
import org.educa.entity.SeguroEntity;
import org.educa.entity.VehiculoEntity;
import org.educa.pool.ConnectionPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlquilerDAOImpl implements AlquilerDAO {
    /**
     * Metodo que buscaremos los alquileres
     * asociados a un cliente
     *
     * @param cliente al cual buscaremos sus
     *                alquileres
     * @return List{@link AlquilerEntity}
     */
    @Override
    public List<AlquilerEntity> findByCliente(ClienteEntity cliente) {
        String sql = "SELECT * FROM alquiler WHERE id_cliente=?";
        List<AlquilerEntity> alquileres = new ArrayList<>();
        try (Connection connection = ConnectionPool.getDataSource().getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);) {
            ps.setInt(1, cliente.getIdCliente());
            try (ResultSet rs = ps.executeQuery();) {
                while (rs.next()) {
                    AlquilerEntity alquiler = new AlquilerEntity();
                    VehiculoEntity vehiculo = new VehiculoEntity();
                    SeguroEntity seguro = new SeguroEntity();
                    alquiler.setIdAlquiler(rs.getInt(1));
                    alquiler.setFechaIni(rs.getDate(2).toLocalDate());
                    alquiler.setFechaFin(rs.getDate(3).toLocalDate());
                    alquiler.setCliente(cliente);
                    vehiculo.setIdVehiculo(rs.getInt(5));
                    alquiler.setVehiculo(vehiculo);
                    seguro.setIdSeguro(rs.getInt(6));
                    alquiler.setSeguro(seguro);
                    alquiler.setPrecio(rs.getBigDecimal(7));
                    alquileres.add(alquiler);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return alquileres;
    }

    /**
     * Metodo para guardar un alquiler
     *
     * @param alquiler que vamos a guardar
     */
    @Override
    public void save(AlquilerEntity alquiler) {
        String sql = "INSERT INTO alquiler(fecha_ini,fecha_fin,id_cliente,id_vehiculo,id_seguro,precio)" +
                "VALUES(?,?,?,?,?,?)";
        try (Connection connection = ConnectionPool.getDataSource().getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(alquiler.getFechaIni()));
            ps.setDate(2, Date.valueOf(alquiler.getFechaFin()));
            ps.setInt(3, alquiler.getCliente().getIdCliente());
            ps.setInt(4, alquiler.getVehiculo().getIdVehiculo());
            ps.setInt(5, alquiler.getSeguro().getIdSeguro());
            ps.setBigDecimal(6, alquiler.getPrecio());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
