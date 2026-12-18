package id.ac.del.siposyandu.view;

import id.ac.del.siposyandu.model.JadwalDetail;
import java.util.List;

/** Kontrak View. Controller hanya mengenal interface ini, sehingga View palsu bisa dipakai di test. */
public interface JadwalView {
    String bacaPerintah();
    String baca(String pertanyaan);
    void tampilkanDaftar(List<JadwalDetail> daftar);
    void tampilkanPesan(String pesan);
    void tampilkanError(String pesan);
}
