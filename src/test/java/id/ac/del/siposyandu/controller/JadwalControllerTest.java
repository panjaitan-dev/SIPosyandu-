package id.ac.del.siposyandu.controller;

import static org.junit.jupiter.api.Assertions.*;

import id.ac.del.siposyandu.dao.*;
import id.ac.del.siposyandu.model.*;
import id.ac.del.siposyandu.service.JadwalServiceImpl;
import id.ac.del.siposyandu.view.JadwalView;
import java.time.LocalDate;
import java.util.*;
import org.junit.jupiter.api.Test;

class JadwalControllerTest {

    /** View palsu: jawaban pengguna disiapkan di depan, keluarannya dicatat. */
    static class ViewPalsu implements JadwalView {
        final Deque<String> jawaban = new ArrayDeque<>();
        final List<String> pesan = new ArrayList<>();
        final List<String> error = new ArrayList<>();
        int jumlahDaftarDitampilkan;

        public String bacaPerintah() { return jawaban.poll(); }
        public String baca(String pertanyaan) { return jawaban.poll(); }
        public void tampilkanDaftar(List<JadwalDetail> daftar) { jumlahDaftarDitampilkan = daftar.size(); }
        public void tampilkanPesan(String p) { pesan.add(p); }
        public void tampilkanError(String p) { error.add(p); }
    }

    private JadwalController buat(ViewPalsu view) {
        AnakDao anakDao = new AnakDaoMemori();
        ImunisasiDao imunisasiDao = new ImunisasiDaoMemori();
        anakDao.simpan(new Anak(1, "Budi", LocalDate.of(2026, 1, 10), "Ani"));
        imunisasiDao.simpan(new ImunisasiWajib(1, "BCG", 1));
        return new JadwalController(
            new JadwalServiceImpl(new JadwalDaoMemori(), anakDao, imunisasiDao), view);
    }

    @Test
    void tambahLaluDaftarMenampilkanSatuJadwal() {
        ViewPalsu view = new ViewPalsu();
        view.jawaban.addAll(List.of("tambah", "1", "1", LocalDate.now().plusDays(2).toString(), "",
                                    "daftar", "keluar"));

        buat(view).jalankan();

        assertEquals(1, view.jumlahDaftarDitampilkan);
        assertTrue(view.error.isEmpty());
    }

    @Test
    void inputBukanAngkaMenghasilkanPesanError() {
        ViewPalsu view = new ViewPalsu();
        view.jawaban.addAll(List.of("selesai", "abc", "keluar"));

        buat(view).jalankan();

        assertEquals(List.of("Masukan harus berupa angka"), view.error);
    }
}
