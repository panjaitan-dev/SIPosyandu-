package id.ac.del.siposyandu.dao;

import id.ac.del.siposyandu.model.Jadwal;
import java.util.List;
import java.util.Optional;

public interface JadwalDao {
    void simpan(Jadwal jadwal);
    Optional<Jadwal> cari(int id);
    List<Jadwal> semua();
    int idBerikutnya();
}
