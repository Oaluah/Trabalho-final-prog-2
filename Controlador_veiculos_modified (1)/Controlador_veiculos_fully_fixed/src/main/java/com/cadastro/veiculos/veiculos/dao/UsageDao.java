package com.cadastro.veiculos.veiculos.dao;

import com.cadastro.veiculos.veiculos.model.Usage;

import java.time.LocalDateTime;
import java.util.List;

public interface UsageDao extends GenericDao<Usage> {
    List<Usage> findByVehicleIdOrderByRetirada(String vehicleId);
    List<Usage> findByDate(java.time.LocalDate date);

    boolean markReturnForVehicle(String vehicleId, LocalDateTime devolucao);
}
