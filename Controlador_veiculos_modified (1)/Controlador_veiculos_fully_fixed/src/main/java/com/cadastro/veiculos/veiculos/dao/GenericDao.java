package com.cadastro.veiculos.veiculos.dao;

import java.util.List;
import java.util.Optional;

public interface GenericDao<T> {
    T save(T t);
    Optional<T> findById(String id);
    List<T> findAll();
    void delete(String id);
}
