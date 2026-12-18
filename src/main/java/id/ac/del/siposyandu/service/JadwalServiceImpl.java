package id.ac.del.siposyandu.service;

import id.ac.del.siposyandu.dao.AnakDao;
import id.ac.del.siposyandu.dao.ImunisasiDao;
import id.ac.del.siposyandu.dao.JadwalDao;
import id.ac.del.siposyandu.model.Jadwal;
import id.ac.del.siposyandu.model.JadwalDetail;
import java.time.LocalDate;
import java.util.List;

/** Tempat semua aturan bisnis jadwal imunisasi. */
public class JadwalServiceImpl implements JadwalService {
    private final JadwalDao jadwalDao;
    private final AnakDao anakDao;
    private final ImunisasiDao imunisasiDao;

    public JadwalServiceImpl(JadwalDao jadwalDao, AnakDao anakDao, ImunisasiDao imunisasiDao) {
        this.jadwalDao = jadwalDao;
        this.anakDao = anakDao;
        this.imunisasiDao = imunisasiDao;
    }

    @Override
    public List<JadwalDetail> daftar() {
        return jadwalDao.semua().stream().map(this::keDetail).toList();
    }

    @Override
    public JadwalDetail cari(int idJadwal) {
        return keDetail(ambil(idJadwal));
    }

    @Override
    public Jadwal tambah(int idAnak, int idImunisasi, LocalDate tanggal, String catatan) {
        anakDao.cari(idAnak)
            .orElseThrow(() -> new IllegalArgumentException("Anak tidak ditemukan"));
        imunisasiDao.cari(idImunisasi)
            .orElseThrow(() -> new IllegalArgumentException("Imunisasi tidak ditemukan"));
        pastikanBukanTanggalLewat(tanggal);

        Jadwal jadwal = new Jadwal(jadwalDao.idBerikutnya(), idAnak, idImunisasi, tanggal, catatan);
        jadwalDao.simpan(jadwal);
        return jadwal;
    }

    @Override
    public void reschedule(int idJadwal, LocalDate tanggalBaru) {
        Jadwal jadwal = ambil(idJadwal);
        pastikanBelumSelesai(jadwal);
        pastikanBukanTanggalLewat(tanggalBaru);
        jadwal.pindahKe(tanggalBaru);
        jadwalDao.simpan(jadwal);
    }

    @Override
    public void selesai(int idJadwal) {
        Jadwal jadwal = ambil(idJadwal);
        pastikanBelumSelesai(jadwal);
        jadwal.tandaiSelesai();
        jadwalDao.simpan(jadwal);
    }

    private Jadwal ambil(int idJadwal) {
        return jadwalDao.cari(idJadwal)
            .orElseThrow(() -> new IllegalArgumentException("Jadwal tidak ditemukan"));
    }

    private void pastikanBelumSelesai(Jadwal jadwal) {
        if (jadwal.sudahSelesai()) {
            throw new IllegalStateException("Jadwal yang sudah selesai tidak bisa diubah");
        }
    }

    private void pastikanBukanTanggalLewat(LocalDate tanggal) {
        if (tanggal.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Tanggal tidak boleh sebelum hari ini");
        }
    }

    private JadwalDetail keDetail(Jadwal j) {
        String namaAnak = anakDao.cari(j.getIdAnak()).map(a -> a.nama()).orElse("?");
        String vaksin = imunisasiDao.cari(j.getIdImunisasi()).map(i -> i.getNamaVaksin()).orElse("?");
        return new JadwalDetail(j.getId(), namaAnak, vaksin, j.getTanggal(), j.getStatus());
    }
}
