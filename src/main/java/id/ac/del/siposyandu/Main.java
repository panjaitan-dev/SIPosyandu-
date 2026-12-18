package id.ac.del.siposyandu;

import id.ac.del.siposyandu.controller.JadwalController;
import id.ac.del.siposyandu.dao.*;
import id.ac.del.siposyandu.model.*;
import id.ac.del.siposyandu.service.JadwalService;
import id.ac.del.siposyandu.service.JadwalServiceImpl;
import id.ac.del.siposyandu.view.KonsolView;
import java.time.LocalDate;

/** Merakit semua bagian aplikasi, lalu menjalankannya. */
public class Main {
    public static void main(String[] args) {
        AnakDao anakDao = new AnakDaoMemori();
        ImunisasiDao imunisasiDao = new ImunisasiDaoMemori();
        JadwalDao jadwalDao = new JadwalDaoMemori();
        isiDataAwal(anakDao, imunisasiDao);

        JadwalService service = new JadwalServiceImpl(jadwalDao, anakDao, imunisasiDao);
        new JadwalController(service, new KonsolView(System.in)).jalankan();
    }

    private static void isiDataAwal(AnakDao anakDao, ImunisasiDao imunisasiDao) {
        anakDao.simpan(new Anak(1, "Budi", LocalDate.of(2026, 1, 10), "Ani"));
        anakDao.simpan(new Anak(2, "Sari", LocalDate.of(2026, 3, 5), "Rina"));
        imunisasiDao.simpan(new ImunisasiWajib(1, "BCG", 1));
        imunisasiDao.simpan(new ImunisasiWajib(2, "Polio", 2));
        imunisasiDao.simpan(new ImunisasiTambahan(3, "Rotavirus", 2));
    }
}
