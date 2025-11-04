package com.cadastro.veiculos.veiculos.dao;

import com.cadastro.veiculos.veiculos.model.Operator;

import java.util.Optional;

public interface OperatorDao extends GenericDao<Operator> {
    Optional<Operator> findByLogin(String login);
}
