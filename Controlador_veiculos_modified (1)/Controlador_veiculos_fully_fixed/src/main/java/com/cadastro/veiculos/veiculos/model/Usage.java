package com.cadastro.veiculos.veiculos.model;

import java.time.LocalDateTime;

public class Usage {
    private String id;
    private String vehicleId;
    private String driverId;
    private String operatorId;
    private LocalDateTime dataHoraRetirada;
    private LocalDateTime dataHoraDevolucao;
    private String observacao;

    public Usage() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getVehicleId() { return vehicleId; }
    public void setVehicleId(String vehicleId) { this.vehicleId = vehicleId; }
    public String getDriverId() { return driverId; }
    public void setDriverId(String driverId) { this.driverId = driverId; }
    public String getOperatorId() { return operatorId; }
    public void setOperatorId(String operatorId) { this.operatorId = operatorId; }
    public LocalDateTime getDataHoraRetirada() { return dataHoraRetirada; }
    public void setDataHoraRetirada(LocalDateTime dataHoraRetirada) { this.dataHoraRetirada = dataHoraRetirada; }
    public LocalDateTime getDataHoraDevolucao() { return dataHoraDevolucao; }
    public void setDataHoraDevolucao(LocalDateTime dataHoraDevolucao) { this.dataHoraDevolucao = dataHoraDevolucao; }
    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
}
