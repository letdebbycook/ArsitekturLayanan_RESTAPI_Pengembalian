package com.debby.pengembalian.vo;

import com.debby.pengembalian.model.Pengembalian;

public class ResponseTemplate {
    public Pengembalian pengembalian;
    public Peminjaman peminjaman;
    public Buku buku;
    public Anggota anggota;

    public ResponseTemplate() {
    }

    public ResponseTemplate(Pengembalian pengembalian, Peminjaman peminjaman, Buku buku, Anggota anggota) {
        this.pengembalian = pengembalian;
        this.peminjaman = peminjaman;
        this.buku = buku;
        this.anggota = anggota;
    }

    public void setPengembalian(Pengembalian pengembalian) {
        this.pengembalian = pengembalian;
    }

    public void setPeminjaman(Peminjaman peminjaman) {
        this.peminjaman = peminjaman;
    }

    public Pengembalian getPengembalian() {
        return pengembalian;
    }

    public Peminjaman getPeminjaman() {
        return peminjaman;
    }

    public void setAnggota(Anggota anggota2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setAnggota'");
    }

    public void setBuku(Buku buku2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setBuku'");
    }

}
