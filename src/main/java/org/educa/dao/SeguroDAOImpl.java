package org.educa.dao;

import org.educa.entity.SeguroEntity;
import org.educa.pool.ConnectionPool;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SeguroDAOImpl implements SeguroDAO {
    /**
     * Metodo para conseguir todos
     * los seguros
     *
     * @return List{@link SeguroEntity}
     */
    @Override
    public List<SeguroEntity> findALL() {
        String sql = "SELECT * FROM seguro";
        List<SeguroEntity> seguros = new ArrayList<>();
        try (Connection connection = ConnectionPool.getDataSource().getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    SeguroEntity seguroEntity = new SeguroEntity();
                    seguroEntity.setIdSeguro(rs.getInt(1));
                    seguroEntity.setNombre(rs.getString(2));
                    seguroEntity.setDescripcion(rs.getString(3));
                    seguros.add(seguroEntity);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return seguros;
    }

    /**
     * Metodo para buscar seguro por id
     *
     * @param idSeguro para buscar su seguro
     * @return {@link SeguroEntity}
     */
    @Override
    public SeguroEntity findByID(Integer idSeguro) {
        String sql = "SELECT * FROM seguro WHERE idSeguro=?";
        SeguroEntity seguroEntity = new SeguroEntity();
        try (Connection connection = ConnectionPool.getDataSource().getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, idSeguro);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    seguroEntity.setIdSeguro(rs.getInt(1));
                    seguroEntity.setNombre(rs.getString(2));
                    seguroEntity.setDescripcion(rs.getString(3));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return seguroEntity;
    }
}
