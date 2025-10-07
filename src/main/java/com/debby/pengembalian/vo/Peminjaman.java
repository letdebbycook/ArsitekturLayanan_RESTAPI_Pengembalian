package com.debby.pengembalian.vo;

public class Peminjaman {
    public Long id;
    public String nama;
    public String judul_buku;
    public String tanggal_dipinjam;
    public String tanggal_kembali;

    public Peminjaman() {
    }

    public Peminjaman(Long id, String judul_buku, String nama, String tanggal_dipinjam, String tanggal_kembali) {
        this.id = id;
        this.judul_buku = judul_buku;
        this.nama = nama;
        this.tanggal_dipinjam = tanggal_dipinjam;
        this.tanggal_kembali = tanggal_kembali;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setJudul_buku(String judul_buku) {
        this.judul_buku = judul_buku;
    }

    public void setTanggal_dipinjam(String tanggal_dipinjam) {
        this.tanggal_dipinjam = tanggal_dipinjam;
    }

    public void setTanggal_kembali(String tanggal_kembali) {
        this.tanggal_kembali = tanggal_kembali;
    }

    public Long getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getJudul_buku() {
        return judul_buku;
    }

    public String getTanggal_dipinjam() {
        return tanggal_dipinjam;
    }

    public String getTanggal_kembali() {
        return tanggal_kembali;
    }

    @Override
    public String toString() {
        return super.toString();
    }

    public String getAnggotaId() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAnggotaId'");
    }

    public String getBukuId() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getBukuId'");
    }
}
