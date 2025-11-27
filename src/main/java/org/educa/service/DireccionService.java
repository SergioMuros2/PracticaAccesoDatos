package org.educa.service;

import org.educa.dao.DireccionDAO;
import org.educa.dao.DireccionDAOImpl;
import org.educa.entity.ClienteEntity;

import java.sql.Connection;
import java.sql.SQLException;

public class DireccionService {

    private final DireccionDAO direccionDAO = new DireccionDAOImpl();

    /**
     * Metodo para salvar las direcciones de
     * un cliente
     *
     * @param connection pasada por parametro
     *                   para hacer rollBack si
     *                   es necesario
     * @param cliente    donde tendra sus direcciones
     *                   asociadas
     * @throws SQLException excepcion de sql
     */
    public void saveDirecciones(Connection connection, ClienteEntity cliente) throws SQLException {
        direccionDAO.saveDirecciones(connection, cliente);
    }
}
