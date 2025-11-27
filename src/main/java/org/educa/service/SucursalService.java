package org.educa.service;

import org.educa.dao.SucursalDAO;
import org.educa.dao.SucursalDAOImpl;
import org.educa.entity.SucursalEntity;

import java.sql.SQLException;
import java.util.List;

public class SucursalService {
    private final SucursalDAO sucursalDAO = new SucursalDAOImpl();

    /**
     * Metodo para conseguir todas las sucursales
     *
     * @return List<{@link SucursalEntity}
     * @throws SQLException excepcion de sql
     */
    public List<SucursalEntity> findAll() throws SQLException {
        return sucursalDAO.findAll();
    }
}
