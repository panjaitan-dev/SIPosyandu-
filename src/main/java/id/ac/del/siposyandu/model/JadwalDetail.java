package id.ac.del.siposyandu.model;

import java.time.LocalDate;

/** Jadwal lengkap dengan nama anak dan vaksin, siap ditampilkan oleh View. */
public record JadwalDetail(int id, String namaAnak, String namaVaksin,
                           LocalDate tanggal, String status) {}
