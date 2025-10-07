package com.debby.pengembalian.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.debby.pengembalian.model.Pengembalian;
import com.debby.pengembalian.repository.PengembalianRepository;
import com.debby.pengembalian.vo.Peminjaman;
import com.debby.pengembalian.vo.Anggota;
import com.debby.pengembalian.vo.Buku;
import com.debby.pengembalian.vo.ResponseTemplate;

@Service

public class PengembalianService {
    @Autowired
    private PengembalianRepository pengembalianRepository;

    @Autowired
    private RestTemplate restTemplate;

    public List<Pengembalian> getAllPengembalian() {
        return pengembalianRepository.findAll();
    }

    public Pengembalian getPengembalianById(Long id) {
        return pengembalianRepository.findById(id).orElse(null);
    }

    public Pengembalian createPengembalian(Pengembalian pengembalian) {
        return pengembalianRepository.save(pengembalian);
    }

    public void deletePengembalian(Long id) {
        pengembalianRepository.deleteById(id);
    }
    public List<ResponseTemplate> getPengembalianWithPeminjamanById(Long id){
        List<ResponseTemplate> responseList = new ArrayList<>();
        Pengembalian pengembalian = getPengembalianById(id);
        Peminjaman peminjaman = restTemplate.getForObject("http://localhost:8086/api/peminjaman/"
                + pengembalian.getPeminjamanId(), Peminjaman.class);
        Anggota anggota = restTemplate.getForObject("http://localhost:8084/api/anggota/"
                + peminjaman.getAnggotaId(), Anggota.class);
        Buku buku = restTemplate.getForObject("http://localhost:8085/api/buku/"
                + peminjaman.getBukuId(), Buku.class);
        ResponseTemplate vo = new ResponseTemplate();
        vo.setPengembalian(pengembalian);
        vo.setPeminjaman(peminjaman);
        vo.setAnggota(anggota);
        vo.setBuku(buku);
        responseList.add(vo);
        return responseList;
    }

}