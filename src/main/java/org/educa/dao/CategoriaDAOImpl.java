package org.educa.dao;

import org.educa.entity.CategoriaEntity;
import org.educa.pool.ConnectionPool;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CategoriaDAOImpl implements CategoriaDAO {
    /**
     * Metodo para buscar categoria por id
     *
     * @param idCategoria id para buscar su
     *                    categoria
     * @return {@link CategoriaEntity}
     */
    @Override
    public CategoriaEntity findById(Integer idCategoria) {
        CategoriaEntity categoria = new CategoriaEntity();
        String sql = "SELECT * FROM categoria WHERE id_categoria=?";
        try (Connection connection = ConnectionPool.getDataSource().getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);) {
            ps.setInt(1, idCategoria);
            try (ResultSet rs = ps.executeQuery();) {
                if (rs.next()) {
                    categoria.setIdCategoria(rs.getInt(1));
                    categoria.setNombre(rs.getString(2));
                    categoria.setDescripcion(rs.getString(3));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return categoria;
    }
}
