package org.educa.service;

import org.educa.dao.ClienteDAO;
import org.educa.dao.ClienteDAOImpl;
import org.educa.entity.ClienteEntity;
import org.educa.pool.ConnectionPool;

import java.sql.Connection;
import java.sql.SQLException;

public class ClienteService {

    private final ClienteDAO clienteDAO = new ClienteDAOImpl();
    private final DireccionService direccionService = new DireccionService();

    /**
     * Metodo para conseguir cliente por dni
     *
     * @param dni para conseguir su cliente
     * @return {@link ClienteEntity}
     * @throws SQLException excepcion de sql
     */
    public ClienteEntity findByDNI(String dni) throws SQLException {
        ClienteEntity clienteEntity = clienteDAO.findClienteByDni(dni);
        if (clienteEntity.getIdCliente() == null) {
            clienteEntity = null;
        }
        return clienteEntity;
    }

    /**
     * Metodo para guardar un cliente
     *
     * @param cliente que vamos a guardar
     * @throws SQLException excepcion de sql
     */
    public void saveCliente(ClienteEntity cliente) throws SQLException {
        try (Connection connection = ConnectionPool.getDataSource().getConnection()) {
            connection.setAutoCommit(false);
            clienteDAO.insertCliente(connection, cliente);
            direccionService.saveDirecciones(connection, cliente);
            connection.commit();
        }
    }
}
