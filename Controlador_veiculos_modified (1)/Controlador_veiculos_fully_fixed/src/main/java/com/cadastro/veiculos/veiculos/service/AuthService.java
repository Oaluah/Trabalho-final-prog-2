package com.cadastro.veiculos.veiculos.service;

import com.cadastro.veiculos.veiculos.dao.OperatorDao;
import com.cadastro.veiculos.veiculos.dao.mongo.OperatorMongoDao;
import com.cadastro.veiculos.veiculos.model.Operator;
import org.mindrot.jbcrypt.BCrypt;

import java.util.Optional;

public class AuthService {
    private final OperatorDao dao = new OperatorMongoDao();

    public Operator authenticate(String login, String password) {
        Optional<Operator> op = dao.findByLogin(login);
        if (!op.isPresent()) return null;
        Operator operator = op.get();
        if (BCrypt.checkpw(password, operator.getSenhaHash())) return operator;
        return null;
    }

    public Operator createOperator(String codigo, String nome, String login, String plainPassword) {
        Operator o = new Operator();
        o.setCodigo(codigo);
        o.setNome(nome);
        o.setLogin(login);
        o.setSenhaHash(BCrypt.hashpw(plainPassword, BCrypt.gensalt()));
        return dao.save(o);
    }
}
