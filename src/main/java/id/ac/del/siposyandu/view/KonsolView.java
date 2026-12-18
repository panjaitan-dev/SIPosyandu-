package id.ac.del.siposyandu.view;

import id.ac.del.siposyandu.model.JadwalDetail;
import java.io.InputStream;
import java.util.List;
import java.util.Scanner;

public class KonsolView implements JadwalView {
    private final Scanner masukan;

    public KonsolView(InputStream sumber) {
        this.masukan = new Scanner(sumber);
    }

    @Override
    public String bacaPerintah() {
        return baca("\nPerintah (daftar/cari/tambah/reschedule/selesai/keluar)").toLowerCase();
    }

    @Override
    public String baca(String pertanyaan) {
        System.out.print(pertanyaan + ": ");
        return masukan.hasNextLine() ? masukan.nextLine().trim() : "keluar";
    }

    @Override
    public void tampilkanDaftar(List<JadwalDetail> daftar) {
        if (daftar.isEmpty()) {
            System.out.println("Belum ada jadwal.");
            return;
        }
        System.out.printf("%-4s %-15s %-12s %-12s %s%n", "ID", "Anak", "Vaksin", "Tanggal", "Status");
        for (JadwalDetail j : daftar) {
            System.out.printf("%-4d %-15s %-12s %-12s %s%n",
                j.id(), j.namaAnak(), j.namaVaksin(), j.tanggal(), j.status());
        }
    }

    @Override public void tampilkanPesan(String pesan) { System.out.println(pesan); }
    @Override public void tampilkanError(String pesan) { System.out.println("Gagal: " + pesan); }
}
