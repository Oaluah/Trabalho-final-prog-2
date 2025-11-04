package com.cadastro.veiculos.veiculos.dao.mongo;

import com.cadastro.veiculos.veiculos.dao.DriverDao;
import com.cadastro.veiculos.veiculos.model.Driver;
import com.cadastro.veiculos.veiculos.util.MongoConnection;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DriverMongoDao implements DriverDao {
    private final MongoCollection<Document> col;

    public DriverMongoDao() {
        col = MongoConnection.getInstance().getDatabase().getCollection("drivers");
        col.createIndex(new Document("cnh", 1));
    }

    private Driver fromDoc(Document d) {
        if (d == null) return null;
        Driver m = new Driver();
        m.setId(d.getObjectId("_id").toHexString());
        m.setNome(d.getString("nome"));
        m.setEndereco(d.getString("endereco"));
        m.setCnh(d.getString("cnh"));
        m.setSetor(d.getString("setor"));
        return m;
    }

    private Document toDoc(Driver m) {
        Document d = new Document();
        if (m.getId() != null) d.put("_id", new ObjectId(m.getId()));
        d.put("nome", m.getNome());
        d.put("endereco", m.getEndereco());
        d.put("cnh", m.getCnh());
        d.put("setor", m.getSetor());
        return d;
    }

    @Override
    public Driver save(Driver m) {
        Document d = toDoc(m);
        if (m.getId() == null) {
            col.insertOne(d);
            m.setId(d.getObjectId("_id").toHexString());
        } else {
            col.replaceOne(Filters.eq("_id", new ObjectId(m.getId())), d);
        }
        return m;
    }

    @Override
    public Optional<Driver> findById(String id) {
        Document d = col.find(Filters.eq("_id", new ObjectId(id))).first();
        return Optional.ofNullable(fromDoc(d));
    }

    @Override
    public List<Driver> findAll() {
        List<Driver> out = new ArrayList<>();
        for (Document d : col.find()) out.add(fromDoc(d));
        return out;
    }

    @Override
    public void delete(String id) {
        col.deleteOne(Filters.eq("_id", new ObjectId(id)));
    }
}
