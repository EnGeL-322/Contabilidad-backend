package com.example.contabilidadbackend.domain;


import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "asiento")
public class Asiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fecha;

    @Enumerated(EnumType.STRING)
    private TipoAsiento tipoAsiento;

    @Enumerated(EnumType.STRING)
    private Operacion operacion;

    private String glosa;

    private BigDecimal totalDebe = BigDecimal.ZERO;
    private BigDecimal totalHaber = BigDecimal.ZERO;
    private Boolean valido = false;

    @OneToMany(mappedBy = "asiento", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AsientoLinea> lineas = new ArrayList<>();

    public enum TipoAsiento {
        APERTURA, NATURALEZA, DESTINO, CENTRALIZACION, AJUSTE, CIERRE, REAPERTURA
    }

    public enum Operacion {
        COMPRA, VENTA, OTRA
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public TipoAsiento getTipoAsiento() { return tipoAsiento; }
    public void setTipoAsiento(TipoAsiento tipoAsiento) { this.tipoAsiento = tipoAsiento; }
    public Operacion getOperacion() { return operacion; }
    public void setOperacion(Operacion operacion) { this.operacion = operacion; }
    public String getGlosa() { return glosa; }
    public void setGlosa(String glosa) { this.glosa = glosa; }
    public BigDecimal getTotalDebe() { return totalDebe; }
    public void setTotalDebe(BigDecimal totalDebe) { this.totalDebe = totalDebe; }
    public BigDecimal getTotalHaber() { return totalHaber; }
    public void setTotalHaber(BigDecimal totalHaber) { this.totalHaber = totalHaber; }
    public Boolean getValido() { return valido; }
    public void setValido(Boolean valido) { this.valido = valido; }
    public List<AsientoLinea> getLineas() { return lineas; }
    public void setLineas(List<AsientoLinea> lineas) { this.lineas = lineas; }
}
