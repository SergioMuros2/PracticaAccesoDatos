package org.educa.dao;

import org.educa.entity.CategoriaEntity;

public interface CategoriaDAO {
    /**
     * Metodo para buscar una categoria
     * por su id
     *
     * @param idCategoria id para buscar su
     *                    categoria
     * @return {@link CategoriaEntity}
     */
    CategoriaEntity findById(Integer idCategoria);
}
