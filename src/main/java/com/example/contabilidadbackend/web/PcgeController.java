package com.example.contabilidadbackend.web;

import com.example.contabilidadbackend.domain.PcgeAccount;
import com.example.contabilidadbackend.repo.PcgeAccountRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/pcge")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class PcgeController {

    private final PcgeAccountRepo repo;

    @GetMapping("/search")
    public List<PcgeAccount> search(@RequestParam String q) {
        return repo.search(q);
    }

    @GetMapping("/{code}/hijos")
    public List<PcgeAccount> hijos(@PathVariable String code) {
        return repo.findByParentCodeOrderByCode(code);
    }

    @GetMapping("/{code}")
    public PcgeAccount byCode(@PathVariable String code) {
        return repo.findByCode(code).orElseThrow();
    }
}

