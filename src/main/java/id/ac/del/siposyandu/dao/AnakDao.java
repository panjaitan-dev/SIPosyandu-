package id.ac.del.siposyandu.dao;

import id.ac.del.siposyandu.model.Anak;
import java.util.List;
import java.util.Optional;

public interface AnakDao {
    void simpan(Anak anak);
    Optional<Anak> cari(int id);
    List<Anak> semua();
}
