package id.ac.del.siposyandu.dao;

import id.ac.del.siposyandu.model.Anak;
import java.util.*;

public class AnakDaoMemori implements AnakDao {
    private final Map<Integer, Anak> data = new LinkedHashMap<>();

    @Override public void simpan(Anak a) { data.put(a.id(), a); }
    @Override public Optional<Anak> cari(int id) { return Optional.ofNullable(data.get(id)); }
    @Override public List<Anak> semua() { return new ArrayList<>(data.values()); }
}
