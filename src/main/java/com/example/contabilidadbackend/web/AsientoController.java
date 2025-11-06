package com.example.contabilidadbackend.web;


import com.example.contabilidadbackend.domain.Asiento;
import com.example.contabilidadbackend.repo.AsientoRepo;
import com.example.contabilidadbackend.service.AsientoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/asientos")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class AsientoController {

    private final AsientoRepo repo;
    private final AsientoService service;

    @GetMapping
    public List<Asiento> all() {
        return repo.findAll(Sort.by("fecha").descending().and(Sort.by("id").descending()));
    }

    @PostMapping
    public Asiento crear(@RequestBody Asiento a) {
        return service.guardar(a);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repo.deleteById(id);
    }

    @PostMapping("/plantilla/compra")
    public Asiento compra(@RequestParam BigDecimal base, @RequestParam BigDecimal igv,
                          @RequestParam(required = false) String proveedorCuenta) {
        return service.plantillaCompra(base, igv, proveedorCuenta);
    }

    @PostMapping("/plantilla/venta")
    public Asiento venta(@RequestParam BigDecimal base, @RequestParam BigDecimal igv,
                         @RequestParam(required = false) String clienteCuenta) {
        return service.plantillaVenta(base, igv, clienteCuenta);
    }
}

