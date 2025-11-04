package com.cadastro.veiculos.veiculos.service;

import com.cadastro.veiculos.veiculos.dao.UsageDao;
import com.cadastro.veiculos.veiculos.dao.mongo.UsageMongoDao;
import com.cadastro.veiculos.veiculos.model.Usage;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class UsageService {
    private final UsageDao dao = new UsageMongoDao();

    public Usage save(Usage u) { return dao.save(u); }
    public Optional<Usage> findById(String id) { return dao.findById(id); }
    public List<Usage> listAll() { return dao.findAll(); }
    public List<Usage> listByVehicleId(String vehicleId) { return dao.findByVehicleIdOrderByRetirada(vehicleId); }
    public List<Usage> listByDate(LocalDate date) { return dao.findByDate(date); }
    public boolean registerReturnByVehicleId(String vehicleId) {
        // procura último Usage do veículo (ordenado por dataHoraRetirada desc) sem dataHoraDevolucao
        // implementa com DAO
        return ((com.cadastro.veiculos.veiculos.dao.mongo.UsageMongoDao) dao).markReturnForVehicle(vehicleId, LocalDateTime.now());
    }
}
