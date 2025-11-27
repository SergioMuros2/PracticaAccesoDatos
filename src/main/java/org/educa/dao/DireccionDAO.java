package org.educa.dao;

import org.educa.entity.ClienteEntity;

import java.sql.Connection;
import java.sql.SQLException;

public interface DireccionDAO {
    /**
     * Metodo para salvar las direcciones de un
     * cliente
     *
     * @param connection para poder realizar
     *                   rollback si fuese
     *                   necesario
     * @param cliente    al cual guardaremos sus direcciones
     * @throws SQLException excepcion de sql
     */
    void saveDirecciones(Connection connection, ClienteEntity cliente) throws SQLException;
}
