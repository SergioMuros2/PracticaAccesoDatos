package org.educa.dao;

import org.educa.entity.ClienteEntity;

import java.sql.Connection;
import java.sql.SQLException;

public interface ClienteDAO {
    /**
     * Metodo para buscar cliente por dni
     *
     * @param dni para buscar el cliente
     * @return {@link ClienteEntity}
     */
    ClienteEntity findClienteByDni(String dni);

    /**
     * Metodo para insertar cliente
     *
     * @param connection para poder realizar
     *                   rollback si fuese
     *                   necesario
     * @param cliente    que vamos a insertar
     * @throws SQLException excepcion de sql
     */
    void insertCliente(Connection connection, ClienteEntity cliente) throws SQLException;
}
