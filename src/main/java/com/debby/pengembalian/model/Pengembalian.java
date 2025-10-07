package com.debby.pengembalian.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Pengembalian {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    public Long peminjamanId;
    public String tanggal_dikembalikan;
    public String terlambat;
    public String denda;

    public String getPeminjamanId() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
