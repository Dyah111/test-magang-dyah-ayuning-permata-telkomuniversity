package com.tabeldata.bootcamp;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "penduduk")
public class Penduduk {
    
    @Id
    @Column(length = 63, nullable = false, unique = true)
    private String nip;

    @Column(name = "nama_lengkap", length = 50, nullable = false)
    private String namaLengkap;

    @Column(name = "tanggal_lahir", nullable = false)
    private LocalDate tanggalLahir;

    @Column(name = "tempat_lahir", length = 50)
    private String tempatLahir;

    // Konstruktor default
    public Penduduk() {
    }

    public Penduduk(String nip, String namaLengkap, LocalDate tanggalLahir, String tempatLahir) {
        this.nip = nip;
        this.namaLengkap = namaLengkap;
        this.tanggalLahir = tanggalLahir;
        this.tempatLahir = tempatLahir;
    }

    // Getter dan setter...
    public String getNip() { return nip; }
    public void setNip(String nip) { this.nip = nip; }

    public String getNamaLengkap() { return namaLengkap; }
    public void setNamaLengkap(String namaLengkap) { this.namaLengkap = namaLengkap; }

    public LocalDate getTanggalLahir() { return tanggalLahir; }
    public void setTanggalLahir(LocalDate tanggalLahir) { this.tanggalLahir = tanggalLahir; }

    public String getTempatLahir() { return tempatLahir; }
    public void setTempatLahir(String tempatLahir) { this.tempatLahir = tempatLahir; }
}