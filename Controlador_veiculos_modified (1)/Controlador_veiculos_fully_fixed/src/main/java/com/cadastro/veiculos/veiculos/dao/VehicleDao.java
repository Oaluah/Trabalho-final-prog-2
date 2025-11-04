package com.cadastro.veiculos.veiculos.dao;

import com.cadastro.veiculos.veiculos.model.Vehicle;

import java.util.List;
import java.util.Optional;

public interface VehicleDao extends GenericDao<Vehicle> {
    Optional<Vehicle> findByPlaca(String placa);
    List<Vehicle> findByMarca(String marca);
}
