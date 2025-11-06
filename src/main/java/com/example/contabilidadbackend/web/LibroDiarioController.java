package com.example.contabilidadbackend.web;


import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping("/api/diario")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class LibroDiarioController {

    private final JdbcTemplate jdbc;

    @GetMapping
    public List<Map<String, Object>> diario(@RequestParam(required = false) String desde,
                                            @RequestParam(required = false) String hasta) {
        String sql = "SELECT * FROM v_libro_diario WHERE 1=1";
        List<Object> params = new ArrayList<>();
        if (desde != null) {
            sql += " AND fecha >= ?";
            params.add(LocalDate.parse(desde));
        }
        if (hasta != null) {
            sql += " AND fecha <= ?";
            params.add(LocalDate.parse(hasta));
        }
        sql += " ORDER BY fecha, asiento_id";
        return jdbc.queryForList(sql, params.toArray());
    }
}


