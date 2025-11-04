package com.cadastro.veiculos.veiculos.dao.mongo;

import com.cadastro.veiculos.veiculos.dao.UsageDao;
import com.cadastro.veiculos.veiculos.model.Usage;
import com.cadastro.veiculos.veiculos.util.MongoConnection;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import static com.mongodb.client.model.Sorts.ascending;

public class UsageMongoDao implements UsageDao {
    private final MongoCollection<Document> col;

    public UsageMongoDao() {
        col = MongoConnection.getInstance().getDatabase().getCollection("usages");
        col.createIndex(new Document("vehicleId", 1).append("dataHoraRetirada", 1));
    }

    private Usage fromDoc(Document d) {
        if (d == null) return null;
        Usage u = new Usage();
        u.setId(d.getObjectId("_id").toHexString());
        u.setVehicleId(d.getString("vehicleId"));
        u.setDriverId(d.getString("driverId"));
        u.setOperatorId(d.getString("operatorId"));
        Date dr = d.getDate("dataHoraRetirada");
        Date dd = d.getDate("dataHoraDevolucao");
        if (dr != null) {
            u.setDataHoraRetirada(LocalDateTime.ofInstant(dr.toInstant(), ZoneId.systemDefault()));
        }
        if (dd != null) {
            u.setDataHoraDevolucao(LocalDateTime.ofInstant(dd.toInstant(), ZoneId.systemDefault()));
        }
        u.setObservacao(d.getString("observacao"));
        return u;
    }

    private Document toDoc(Usage u) {
        Document d = new Document();
        if (u.getId() != null) d.put("_id", new ObjectId(u.getId()));
        d.put("vehicleId", u.getVehicleId());
        d.put("driverId", u.getDriverId());
        d.put("operatorId", u.getOperatorId());
        if (u.getDataHoraRetirada() != null)
            d.put("dataHoraRetirada", java.util.Date.from(u.getDataHoraRetirada().atZone(ZoneId.systemDefault()).toInstant()));

        if (u.getDataHoraDevolucao() != null)
            d.put("dataHoraDevolucao", java.util.Date.from(u.getDataHoraDevolucao().atZone(ZoneId.systemDefault()).toInstant()));

        d.put("observacao", u.getObservacao());

        return d;
    }

    @Override
    public Usage save(Usage u) {
        Document d = toDoc(u);
        if (u.getId() == null) {
            col.insertOne(d);
            u.setId(d.getObjectId("_id").toHexString());
        } else {
            col.replaceOne(Filters.eq("_id", new ObjectId(u.getId())), d);
        }
        return u;
    }

    @Override
    public Optional<Usage> findById(String id) {
        Document d = col.find(Filters.eq("_id", new ObjectId(id))).first();
        return Optional.ofNullable(fromDoc(d));
    }

    @Override
    public List<Usage> findAll() {
        List<Usage> out = new ArrayList<>();
        for (Document d : col.find().sort(ascending("dataHoraRetirada"))) out.add(fromDoc(d));
        return out;
    }

    @Override
    public void delete(String id) {
        col.deleteOne(Filters.eq("_id", new ObjectId(id)));
    }

    @Override
    public List<Usage> findByVehicleIdOrderByRetirada(String vehicleId) {
        List<Usage> out = new ArrayList<>();
        for (Document d : col.find(Filters.eq("vehicleId", vehicleId)).sort(ascending("dataHoraRetirada"))) out.add(fromDoc(d));
        return out;
    }

    @Override
    public List<Usage> findByDate(LocalDate date) {
        List<Usage> out = new ArrayList<>();
        java.util.Date start = java.util.Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant());
        java.util.Date end = java.util.Date.from(date.plusDays(1).atStartOfDay(ZoneId.systemDefault()).toInstant());
        for (Document d : col.find(Filters.and(Filters.gte("dataHoraRetirada", start), Filters.lt("dataHoraRetirada", end))).sort(ascending("dataHoraRetirada"))) out.add(fromDoc(d));
        return out;
    }
    @Override
    public boolean markReturnForVehicle(String vehicleId, LocalDateTime devolucao) {
        // col é MongoCollection<Document> (já existente no arquivo)
        Document found = col.find(Filters.and(Filters.eq("vehicleId", vehicleId), Filters.exists("dataHoraDevolucao", false)))
                .sort(Sorts.descending("dataHoraRetirada"))
                .first();
        if (found == null) return false;
        ObjectId id = found.getObjectId("_id");
        Document update = new Document("$set", new Document("dataHoraDevolucao", Date.from(devolucao.atZone(ZoneId.systemDefault()).toInstant())));
        col.updateOne(Filters.eq("_id", id), update);
        return true;
    }

}
