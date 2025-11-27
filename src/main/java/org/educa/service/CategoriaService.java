package org.educa.service;

import org.educa.dao.CategoriaDAO;
import org.educa.dao.CategoriaDAOImpl;
import org.educa.entity.CategoriaEntity;

import java.sql.SQLException;

public class CategoriaService {
    private final CategoriaDAO categoriaDAO = new CategoriaDAOImpl();

    /**
     * Metodo para buscar categoria por id
     *
     * @param idCategoria con la que buscaremos
     *                    la categoria
     * @return {@link CategoriaEntity}
     * @throws SQLException excepcion de sql
     */
    public CategoriaEntity findById(Integer idCategoria) throws SQLException {
        return categoriaDAO.findById(idCategoria);
    }
}
