package org.educa.service;

import org.educa.dao.AlquilerDAO;
import org.educa.dao.AlquilerDAOImpl;
import org.educa.entity.AlquilerEntity;
import org.educa.entity.ClienteEntity;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlquilerService {
    private static final BigDecimal DESCUENTO = BigDecimal.valueOf(0.05);
    private final VehiculoService vehiculoService = new VehiculoService();
    private final SeguroService seguroService = new SeguroService();
    private final AlquilerDAO alquilerDAO = new AlquilerDAOImpl();

    /**
     * Metodo para buscar por cliente sus alquileres
     *
     * @param cliente al cual buscaremos sus alquileres
     * @return List{@link AlquilerEntity}
     * @throws SQLException excepcion de sql
     */
    public List<AlquilerEntity> findByCliente(ClienteEntity cliente) throws SQLException {
        List<AlquilerEntity> alquilerEntities = new ArrayList<>();
        for (AlquilerEntity alquiler : alquilerDAO.findByCliente(cliente)) {
            alquiler.setVehiculo(vehiculoService.findById(
                    alquiler.getVehiculo().getIdVehiculo()));
            alquilerEntities.add(alquiler);
        }

        return alquilerEntities;
    }

    /**
     * Metodo para guardar un alquiler
     *
     * @param alquiler que vamos a guardar
     * @throws SQLException excepcion de sql
     */
    public void save(AlquilerEntity alquiler) throws SQLException {
        alquilerDAO.save(alquiler);
    }

    /**
     * Metodo para calcular precio final
     * del alquiler
     *
     * @param alquiler      con el que calcularemos
     *                      su precio
     * @param numAlquileres para verificar si
     *                      tiene derecho a
     *                      descuento
     */
    public void calculatePrecio(AlquilerEntity alquiler, int numAlquileres) {
        int dias = alquiler.getFechaIni().until(alquiler.getFechaFin()).getDays();
        BigDecimal diasAlquiler = BigDecimal.valueOf(dias);
        BigDecimal vehiculoPrecio = BigDecimal.ZERO;
        BigDecimal seguroPrecio = BigDecimal.ZERO;
        BigDecimal precioTotal = BigDecimal.ZERO;
        vehiculoPrecio = vehiculoPrecio.add
                (vehiculoService.getPrecioPorDia(alquiler.getVehiculo()).multiply(diasAlquiler));
        seguroPrecio = seguroPrecio.add
                (seguroService.getPrecioPorDia(alquiler.getSeguro()).multiply(diasAlquiler));
        precioTotal = precioTotal.add(vehiculoPrecio.add(seguroPrecio));
        if (numAlquileres > 10) {
            alquiler.setPrecio((precioTotal.subtract(precioTotal.multiply(DESCUENTO))));
        } else {
            alquiler.setPrecio((precioTotal));
        }
    }
}
