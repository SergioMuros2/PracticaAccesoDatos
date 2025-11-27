package org.educa.dao;

import org.educa.entity.SeguroEntity;

import java.util.List;

public interface SeguroDAO {
    /**
     * Metodo para conseguir todos los seguros
     *
     * @return List{@link SeguroEntity}
     */
    List<SeguroEntity> findALL();

    /**
     * Metodo para buscar seguro por id
     *
     * @param idSeguro para buscar su seguro
     * @return {@link SeguroEntity}
     */
    SeguroEntity findByID(Integer idSeguro);
}
