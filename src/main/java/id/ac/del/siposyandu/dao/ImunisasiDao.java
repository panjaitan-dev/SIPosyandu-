package id.ac.del.siposyandu.dao;

import id.ac.del.siposyandu.model.Imunisasi;
import java.util.List;
import java.util.Optional;

public interface ImunisasiDao {
    void simpan(Imunisasi imunisasi);
    Optional<Imunisasi> cari(int id);
    List<Imunisasi> semua();
}
