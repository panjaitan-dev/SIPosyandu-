package id.ac.del.siposyandu.model;

/** Jenis imunisasi. Kelas abstrak: turunannya menentukan keterangan jenisnya. */
public abstract class Imunisasi {
    private final int id;
    private final String namaVaksin;
    private final int usiaBulan;

    protected Imunisasi(int id, String namaVaksin, int usiaBulan) {
        this.id = id;
        this.namaVaksin = namaVaksin;
        this.usiaBulan = usiaBulan;
    }

    public int getId() { return id; }
    public String getNamaVaksin() { return namaVaksin; }
    public int getUsiaBulan() { return usiaBulan; }

    /** Polimorfisme: tiap turunan memberi keterangan berbeda. */
    public abstract String getKeterangan();
}
