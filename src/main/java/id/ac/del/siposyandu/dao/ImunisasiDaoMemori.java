package id.ac.del.siposyandu.dao;

import id.ac.del.siposyandu.model.Imunisasi;
import java.util.*;

public class ImunisasiDaoMemori implements ImunisasiDao {
    private final Map<Integer, Imunisasi> data = new LinkedHashMap<>();

    @Override public void simpan(Imunisasi i) { data.put(i.getId(), i); }
    @Override public Optional<Imunisasi> cari(int id) { return Optional.ofNullable(data.get(id)); }
    @Override public List<Imunisasi> semua() { return new ArrayList<>(data.values()); }
}
