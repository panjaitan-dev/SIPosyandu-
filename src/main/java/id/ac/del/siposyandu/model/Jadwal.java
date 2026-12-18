package id.ac.del.siposyandu.model;

import java.time.LocalDate;

/** Jadwal imunisasi seorang anak. Status hanya berubah lewat method di kelas ini. */
public class Jadwal {
    public static final String TERJADWAL = "TERJADWAL";
    public static final String SELESAI = "SELESAI";

    private final int id;
    private final int idAnak;
    private final int idImunisasi;
    private LocalDate tanggal;
    private String status = TERJADWAL;
    private String catatan;

    public Jadwal(int id, int idAnak, int idImunisasi, LocalDate tanggal, String catatan) {
        this.id = id;
        this.idAnak = idAnak;
        this.idImunisasi = idImunisasi;
        this.tanggal = tanggal;
        this.catatan = catatan;
    }

    public void pindahKe(LocalDate tanggalBaru) { this.tanggal = tanggalBaru; }
    public void tandaiSelesai() { this.status = SELESAI; }
    public boolean sudahSelesai() { return SELESAI.equals(status); }

    public int getId() { return id; }
    public int getIdAnak() { return idAnak; }
    public int getIdImunisasi() { return idImunisasi; }
    public LocalDate getTanggal() { return tanggal; }
    public String getStatus() { return status; }
    public String getCatatan() { return catatan; }
}
