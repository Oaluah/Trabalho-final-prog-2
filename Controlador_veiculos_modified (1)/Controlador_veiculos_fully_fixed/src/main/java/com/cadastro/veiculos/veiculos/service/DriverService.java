package com.cadastro.veiculos.veiculos.service;

import com.cadastro.veiculos.veiculos.dao.DriverDao;
import com.cadastro.veiculos.veiculos.dao.mongo.DriverMongoDao;
import com.cadastro.veiculos.veiculos.model.Driver;

import java.util.List;
import java.util.Optional;

public class DriverService {
    private final DriverDao dao = new DriverMongoDao();

    public Driver save(Driver d) { return dao.save(d); }
    public Optional<Driver> findById(String id) { return dao.findById(id); }
    public List<Driver> listAll() { return dao.findAll(); }
    public void delete(String id) { dao.delete(id); }
    public boolean existsByCnh(String cnh) {
        if (cnh == null) return false;
        return dao.findAll().stream()
                .anyMatch(d -> d.getCnh() != null && d.getCnh().equalsIgnoreCase(cnh.trim()));
    }

}
