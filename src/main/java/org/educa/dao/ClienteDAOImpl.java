package org.educa.dao;

import org.educa.entity.ClienteEntity;
import org.educa.pool.ConnectionPool;

import java.sql.*;

public class ClienteDAOImpl implements ClienteDAO {

    /**
     * Metodo para buscar cliente por dni
     *
     * @param dni para buscar el cliente
     * @return {@link ClienteEntity}
     */
    @Override
    public ClienteEntity findClienteByDni(String dni) {
        ClienteEntity cliente = new ClienteEntity();
        String sql = "SELECT * FROM cliente WHERE dni=?";
        try (Connection connection = ConnectionPool.getDataSource().getConnection();
             PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);) {
            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    cliente.setIdCliente(Integer.parseInt(String.valueOf(rs.getInt(1))));
                    cliente.setNombre(rs.getString(2));
                    cliente.setPrimerApellido(rs.getString(3));
                    cliente.setSegundoApellido(rs.getString(4));
                    cliente.setEmail(rs.getString(5));
                    cliente.setDni(rs.getString(6));
                    cliente.setTelefono(rs.getString(7));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return cliente;
    }

    /**
     * Metodo para insertar un cliente
     *
     * @param connection para poder realizar
     *                   rollback si fuese
     *                   necesario
     * @param cliente    que vamos a insertar
     * @throws SQLException excepcion de sql
     */
    @Override
    public void insertCliente(Connection connection, ClienteEntity cliente) throws SQLException {
        String sql = "INSERT INTO cliente(nombre,p_apellido,s_apellido,email,dni,telefono) VALUES(?,?,?,?,?,?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);) {
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getPrimerApellido());
            ps.setString(3, cliente.getSegundoApellido());
            ps.setString(4, cliente.getEmail());
            ps.setString(5, cliente.getDni());
            ps.setString(6, cliente.getTelefono());
            ps.executeUpdate();
            cliente.setIdCliente(getIdFromInsert(ps));
        } catch (SQLException e) {
            connection.rollback();
            throw new RuntimeException(e);
        }
    }

    /**
     * Metodo auxiliar para conseguir el
     * id,es decir los valores autogenerados
     * en la base de datos
     *
     * @param ps preparedStatement
     * @return IdCliente
     * @throws SQLException excepcion de sql
     */
    public int getIdFromInsert(PreparedStatement ps) throws SQLException {
        try (ResultSet rs = ps.getGeneratedKeys()) {
            if (rs.next()) {
                return rs.getInt(1);
            } else {
                throw new SQLException("No se pudo insertar el cliente");
            }
        }
    }
}
