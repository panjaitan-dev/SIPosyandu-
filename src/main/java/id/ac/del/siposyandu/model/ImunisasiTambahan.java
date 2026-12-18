package id.ac.del.siposyandu.model;

public class ImunisasiTambahan extends Imunisasi {
    public ImunisasiTambahan(int id, String namaVaksin, int usiaBulan) {
        super(id, namaVaksin, usiaBulan);
    }

    @Override
    public String getKeterangan() { return "Tambahan"; }
}
