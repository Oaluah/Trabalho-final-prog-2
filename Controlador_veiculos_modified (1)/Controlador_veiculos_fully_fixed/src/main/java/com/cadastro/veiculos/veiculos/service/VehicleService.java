package com.cadastro.veiculos.veiculos.service;

import com.cadastro.veiculos.veiculos.dao.VehicleDao;
import com.cadastro.veiculos.veiculos.dao.mongo.VehicleMongoDao;
import com.cadastro.veiculos.veiculos.model.Vehicle;

import java.util.List;
import java.util.Optional;

public class VehicleService {
    private final VehicleDao dao = new VehicleMongoDao();

    public Vehicle save(Vehicle v) { return dao.save(v); }
    public Optional<Vehicle> findByPlaca(String placa) { return dao.findByPlaca(placa); }
    public Optional<Vehicle> findById(String id) { return dao.findById(id); }
    public List<Vehicle> listAll() { return dao.findAll(); }
    public void delete(String id) { dao.delete(id); }
}
