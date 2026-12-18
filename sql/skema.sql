CREATE TABLE anak (
  id_anak INT PRIMARY KEY,
  nama VARCHAR(100) NOT NULL,
  tanggal_lahir DATE NOT NULL,
  nama_ibu VARCHAR(100) NOT NULL
);
CREATE TABLE imunisasi (
  id_imunisasi INT PRIMARY KEY,
  nama_vaksin VARCHAR(50) NOT NULL,
  usia_bulan INT NOT NULL,
  jenis VARCHAR(10) NOT NULL CHECK (jenis IN ('WAJIB','TAMBAHAN'))
);
CREATE TABLE jadwal (
  id_jadwal INT PRIMARY KEY,
  id_anak INT NOT NULL,
  id_imunisasi INT NOT NULL,
  tanggal DATE NOT NULL,
  status VARCHAR(10) NOT NULL,
  catatan VARCHAR(200),
  FOREIGN KEY (id_anak) REFERENCES anak(id_anak),
  FOREIGN KEY (id_imunisasi) REFERENCES imunisasi(id_imunisasi)
);
