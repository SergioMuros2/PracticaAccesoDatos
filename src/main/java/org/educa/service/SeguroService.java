package org.educa.service;

import org.educa.dao.SeguroDAO;
import org.educa.dao.SeguroDAOImpl;
import org.educa.entity.SeguroEntity;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class SeguroService {
    private final SeguroDAO seguroDAO = new SeguroDAOImpl();

    /**
     * Metodo para conseguir todos los seguros
     *
     * @return List{@link SeguroEntity}
     * @throws SQLException excepcion de sql
     */
    public List<SeguroEntity> findAll() throws SQLException {
        return seguroDAO.findALL();
    }

    /**
     * Metodo para conseguir {@link SeguroEntity}
     * por id
     *
     * @param idSeguro con el que buscaremos el
     *                 {@link SeguroEntity}
     * @return {@link SeguroEntity}
     * @throws SQLException excepcion de sql
     */
    public SeguroEntity findById(Integer idSeguro) throws SQLException {
        return seguroDAO.findByID(idSeguro);
    }

    /**
     * Metodo para calcular precio por dia del
     * seguro
     *
     * @param seguro con el que calcularemos su
     *               precio por dia
     * @return precio por dia
     */
    public BigDecimal getPrecioPorDia(SeguroEntity seguro) {
        BigDecimal precioPorDia = BigDecimal.ZERO;
        if (seguro.getNombre().equalsIgnoreCase("A terceros")) {
            precioPorDia = precioPorDia.add(BigDecimal.valueOf(5));
        } else if (seguro.getNombre().equalsIgnoreCase("Franquicia 300")) {
            precioPorDia = precioPorDia.add(BigDecimal.valueOf(20));
        } else if (seguro.getNombre().equalsIgnoreCase("Franquicia 150")) {
            precioPorDia = precioPorDia.add(BigDecimal.valueOf(35));
        } else if (seguro.getNombre().equalsIgnoreCase("A todo riesgo")) {
            precioPorDia = precioPorDia.add(BigDecimal.valueOf(50));
        } else {
            throw new RuntimeException("Error con los precios del seguro");
        }
        return precioPorDia;
    }
}
