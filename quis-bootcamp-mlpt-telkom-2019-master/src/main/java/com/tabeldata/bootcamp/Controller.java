package com.tabeldata.bootcamp;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/penduduk")
public class Controller {

    private final PendudukRepositori repository;
    
    public Controller (PendudukRepositori repository) {
        this.repository = repository;
    }

    //untuk menampilkan list data penduduk
    @GetMapping
    public List<Penduduk> getAllPenduduk() {
        return repository.findAll();
    }

    //tambah data
    @PostMapping
    public Penduduk addPenduduk(@RequestBody Penduduk penduduk) {
        return repository.save(penduduk);
    }
    
    //update data
    @PutMapping("/{nip}")
    public Penduduk updatePenduduk(@PathVariable String nip, @RequestBody Penduduk penduduk) {
        penduduk.setNip(nip);
        return repository.save(penduduk);
    }

    //findById
    @GetMapping("/{nip}")
    public Optional<Penduduk> getPendudukById(@PathVariable String nip) {
        return repository.findById(nip);
    }
    
    //deleteById
    @DeleteMapping("/{nip}")
    public void deletePenduduk(@PathVariable String nip) {
        repository.deleteById(nip);
    }
}
