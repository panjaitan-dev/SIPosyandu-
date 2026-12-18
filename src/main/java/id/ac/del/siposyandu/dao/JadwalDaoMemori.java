package id.ac.del.siposyandu.dao;

import id.ac.del.siposyandu.model.Jadwal;
import java.util.*;

/** DAO sementara yang menyimpan data di memori. Dipakai untuk test tanpa database. */
public class JadwalDaoMemori implements JadwalDao {
    private final Map<Integer, Jadwal> data = new LinkedHashMap<>();

    @Override public void simpan(Jadwal j) { data.put(j.getId(), j); }
    @Override public Optional<Jadwal> cari(int id) { return Optional.ofNullable(data.get(id)); }
    @Override public List<Jadwal> semua() { return new ArrayList<>(data.values()); }
    @Override public int idBerikutnya() { return data.size() + 1; }
}
