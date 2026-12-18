package id.ac.del.siposyandu.service;

import id.ac.del.siposyandu.model.Jadwal;
import id.ac.del.siposyandu.model.JadwalDetail;
import java.time.LocalDate;
import java.util.List;

public interface JadwalService {
    List<JadwalDetail> daftar();
    JadwalDetail cari(int idJadwal);
    Jadwal tambah(int idAnak, int idImunisasi, LocalDate tanggal, String catatan);
    void reschedule(int idJadwal, LocalDate tanggalBaru);
    void selesai(int idJadwal);
}
