package com.cadastro.veiculos.veiculos.dao.mongo;

import com.cadastro.veiculos.veiculos.dao.OperatorDao;
import com.cadastro.veiculos.veiculos.model.Operator;
import com.cadastro.veiculos.veiculos.util.MongoConnection;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OperatorMongoDao implements OperatorDao {
    private final MongoCollection<Document> col;

    public OperatorMongoDao() {
        col = MongoConnection.getInstance().getDatabase().getCollection("operators");
        col.createIndex(new Document("login", 1));
    }

    private Operator fromDoc(Document d) {
        if (d == null) return null;
        Operator o = new Operator();
        o.setId(d.getObjectId("_id").toHexString());
        o.setCodigo(d.getString("codigo"));
        o.setNome(d.getString("nome"));
        o.setLogin(d.getString("login"));
        o.setSenhaHash(d.getString("senhaHash"));
        return o;
    }

    private Document toDoc(Operator o) {
        Document d = new Document();
        if (o.getId() != null) d.put("_id", new ObjectId(o.getId()));
        d.put("codigo", o.getCodigo());
        d.put("nome", o.getNome());
        d.put("login", o.getLogin());
        d.put("senhaHash", o.getSenhaHash());
        return d;
    }

    @Override
    public Operator save(Operator o) {
        Document d = toDoc(o);
        if (o.getId() == null) {
            col.insertOne(d);
            o.setId(d.getObjectId("_id").toHexString());
        } else {
            col.replaceOne(Filters.eq("_id", new ObjectId(o.getId())), d);
        }
        return o;
    }

    @Override
    public Optional<Operator> findById(String id) {
        Document d = col.find(Filters.eq("_id", new ObjectId(id))).first();
        return Optional.ofNullable(fromDoc(d));
    }

    @Override
    public List<Operator> findAll() {
        List<Operator> out = new ArrayList<>();
        for (Document d : col.find()) out.add(fromDoc(d));
        return out;
    }

    @Override
    public void delete(String id) {
        col.deleteOne(Filters.eq("_id", new ObjectId(id)));
    }

    @Override
    public Optional<Operator> findByLogin(String login) {
        Document d = col.find(Filters.eq("login", login)).first();
        return Optional.ofNullable(fromDoc(d));
    }
}
