package com.cadastro.veiculos.veiculos.service;

import com.cadastro.veiculos.veiculos.dao.OperatorDao;
import com.cadastro.veiculos.veiculos.dao.mongo.OperatorMongoDao;
import com.cadastro.veiculos.veiculos.model.Operator;
import org.mindrot.jbcrypt.BCrypt;

import java.util.List;
import java.util.Optional;

public class OperatorService {
    private final OperatorDao dao = new OperatorMongoDao();

    public Operator save(Operator o, String rawPassword) {
        if (rawPassword != null && !rawPassword.isEmpty()) {
            o.setSenhaHash(BCrypt.hashpw(rawPassword, BCrypt.gensalt()));
        }
        return dao.save(o);
    }

    public Optional<Operator> findById(String id) { return dao.findById(id); }
    public List<Operator> listAll() { return dao.findAll(); }
    public Optional<Operator> findByLogin(String login) { return dao.findByLogin(login); }
    public void delete(String id) { dao.delete(id); }
}
