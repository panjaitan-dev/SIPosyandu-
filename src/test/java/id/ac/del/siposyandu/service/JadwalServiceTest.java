package id.ac.del.siposyandu.service;

import static org.junit.jupiter.api.Assertions.*;

import id.ac.del.siposyandu.dao.*;
import id.ac.del.siposyandu.model.*;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class JadwalServiceTest {
    private JadwalService service;

    @BeforeEach
    void siapkan() {
        AnakDao anakDao = new AnakDaoMemori();
        ImunisasiDao imunisasiDao = new ImunisasiDaoMemori();
        anakDao.simpan(new Anak(1, "Budi", LocalDate.of(2026, 1, 10), "Ani"));
        imunisasiDao.simpan(new ImunisasiWajib(1, "BCG", 1));
        service = new JadwalServiceImpl(new JadwalDaoMemori(), anakDao, imunisasiDao);
        service.tambah(1, 1, LocalDate.now().plusDays(1), "");
    }

    @Test
    void rescheduleMengubahTanggal() {
        LocalDate baru = LocalDate.now().plusDays(5);
        service.reschedule(1, baru);
        assertEquals(baru, service.cari(1).tanggal());
    }

    @Test
    void rescheduleKeTanggalLewatDitolak() {
        assertThrows(IllegalArgumentException.class,
            () -> service.reschedule(1, LocalDate.now().minusDays(1)));
    }

    @Test
    void jadwalSelesaiTidakBisaDiubah() {
        service.selesai(1);
        assertThrows(IllegalStateException.class,
            () -> service.reschedule(1, LocalDate.now().plusDays(5)));
    }

    @Test
    void tambahDenganAnakTidakAdaDitolak() {
        assertThrows(IllegalArgumentException.class,
            () -> service.tambah(99, 1, LocalDate.now(), ""));
    }
}
