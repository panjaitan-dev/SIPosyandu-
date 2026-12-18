package id.ac.del.siposyandu.controller;

import id.ac.del.siposyandu.service.JadwalService;
import id.ac.del.siposyandu.view.JadwalView;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

/** Menghubungkan View dan Service. Tidak berisi aturan bisnis. */
public class JadwalController {
    private final JadwalService service;
    private final JadwalView view;

    public JadwalController(JadwalService service, JadwalView view) {
        this.service = service;
        this.view = view;
    }

    public void jalankan() {
        boolean lanjut = true;
        while (lanjut) {
            lanjut = proses(view.bacaPerintah());
        }
        view.tampilkanPesan("Sampai jumpa.");
    }

    /** Mengembalikan false bila program harus berhenti. */
    boolean proses(String perintah) {
        try {
            switch (perintah) {
                case "daftar" -> view.tampilkanDaftar(service.daftar());
                case "cari" -> view.tampilkanDaftar(List.of(service.cari(bacaAngka("ID jadwal"))));
                case "tambah" -> tambah();
                case "reschedule" -> reschedule();
                case "selesai" -> selesai();
                case "keluar" -> { return false; }
                default -> view.tampilkanError("Perintah tidak dikenal");
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            view.tampilkanError(e.getMessage());
        }
        return true;
    }

    private void tambah() {
        int idAnak = bacaAngka("ID anak");
        int idImunisasi = bacaAngka("ID imunisasi");
        LocalDate tanggal = bacaTanggal("Tanggal (yyyy-mm-dd)");
        String catatan = view.baca("Catatan");
        service.tambah(idAnak, idImunisasi, tanggal, catatan);
        view.tampilkanPesan("Jadwal ditambahkan.");
    }

    private void reschedule() {
        int id = bacaAngka("ID jadwal");
        service.reschedule(id, bacaTanggal("Tanggal baru (yyyy-mm-dd)"));
        view.tampilkanPesan("Jadwal diubah.");
    }

    private void selesai() {
        service.selesai(bacaAngka("ID jadwal"));
        view.tampilkanPesan("Jadwal ditandai selesai.");
    }

    private int bacaAngka(String pertanyaan) {
        try {
            return Integer.parseInt(view.baca(pertanyaan));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Masukan harus berupa angka");
        }
    }

    private LocalDate bacaTanggal(String pertanyaan) {
        try {
            return LocalDate.parse(view.baca(pertanyaan));
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Format tanggal harus yyyy-mm-dd");
        }
    }
}
