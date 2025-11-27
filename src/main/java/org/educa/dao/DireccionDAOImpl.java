package org.educa.dao;

import org.educa.entity.ClienteEntity;
import org.educa.entity.DireccionEntity;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class DireccionDAOImpl implements DireccionDAO {
    /**
     * Metodo para salvar direcciones de un cliente
     *
     * @param connection para poder realizar
     *                   rollback si fuese
     *                   necesario
     * @param cliente    al cual guardaremos sus direcciones
     * @throws SQLException excepcion de sql
     */
    @Override
    public void saveDirecciones(Connection connection, ClienteEntity cliente) throws SQLException {
        String sql = "INSERT INTO direccion(calle,ciudad,pais,c_p,id_cliente) VALUES (?,?,?,?,?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            for (DireccionEntity direccion : cliente.getDirecciones()) {
                ps.setString(1, direccion.getCalle());
                ps.setString(2, direccion.getCiudad());
                ps.setString(3, direccion.getPais());
                ps.setString(4, direccion.getCp());
                ps.setInt(5, Integer.parseInt(String.valueOf(cliente.getIdCliente())));
                ps.addBatch();
            }
            ps.executeBatch();
        } catch (SQLException e) {
            connection.rollback();
            throw new RuntimeException(e);
        }
    }

}
