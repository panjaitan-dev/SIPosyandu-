package id.ac.del.siposyandu.model;

import java.time.LocalDate;

/** Data seorang anak yang imunisasinya dicatat di posyandu. */
public record Anak(int id, String nama, LocalDate tanggalLahir, String namaIbu) {}
