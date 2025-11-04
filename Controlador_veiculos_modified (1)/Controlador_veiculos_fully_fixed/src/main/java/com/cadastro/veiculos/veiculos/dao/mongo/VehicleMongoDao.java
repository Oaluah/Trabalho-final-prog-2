package com.cadastro.veiculos.veiculos.dao.mongo;

import com.cadastro.veiculos.veiculos.dao.VehicleDao;
import com.cadastro.veiculos.veiculos.model.Vehicle;
import com.cadastro.veiculos.veiculos.util.MongoConnection;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.mongodb.client.model.Sorts.ascending;

public class VehicleMongoDao implements VehicleDao {
    private final MongoCollection<Document> col;

    public VehicleMongoDao() {
        col = MongoConnection.getInstance().getDatabase().getCollection("vehicles");
        col.createIndex(new Document("placa", 1));
    }

    private Vehicle fromDoc(Document d) {
        if (d == null) return null;
        Vehicle v = new Vehicle();
        v.setId(d.getObjectId("_id").toHexString());
        v.setMarca(d.getString("marca"));
        v.setModelo(d.getString("modelo"));
        v.setPlaca(d.getString("placa"));
        v.setObservacoes(d.getString("observacoes"));
        return v;
    }

    private Document toDoc(Vehicle v) {
        Document d = new Document();
        if (v.getId() != null) d.put("_id", new ObjectId(v.getId()));
        d.put("marca", v.getMarca());
        d.put("modelo", v.getModelo());
        d.put("placa", v.getPlaca());
        d.put("observacoes", v.getObservacoes());
        return d;
    }

    @Override
    public Vehicle save(Vehicle v) {
        Document d = toDoc(v);
        if (v.getId() == null) {
            col.insertOne(d);
            v.setId(d.getObjectId("_id").toHexString());
        } else {
            col.replaceOne(Filters.eq("_id", new ObjectId(v.getId())), d);
        }
        return v;
    }

    @Override
    public Optional<Vehicle> findById(String id) {
        Document d = col.find(Filters.eq("_id", new ObjectId(id))).first();
        return Optional.ofNullable(fromDoc(d));
    }

    @Override
    public List<Vehicle> findAll() {
        List<Vehicle> out = new ArrayList<>();
        for (Document d : col.find().sort(ascending("placa"))) {
            out.add(fromDoc(d));
        }
        return out;
    }

    @Override
    public void delete(String id) {
        col.deleteOne(Filters.eq("_id", new ObjectId(id)));
    }

    @Override
    public Optional<Vehicle> findByPlaca(String placa) {
        Document d = col.find(Filters.eq("placa", placa)).first();
        return Optional.ofNullable(fromDoc(d));
    }

    @Override
    public List<Vehicle> findByMarca(String marca) {
        List<Vehicle> out = new ArrayList<>();
        for (Document d : col.find(Filters.eq("marca", marca))) out.add(fromDoc(d));
        return out;
    }
}
