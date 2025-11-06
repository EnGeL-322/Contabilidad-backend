package com.example.contabilidadbackend.service;

import com.example.contabilidadbackend.domain.Asiento;
import com.example.contabilidadbackend.domain.AsientoLinea;
import com.example.contabilidadbackend.repo.AsientoRepo;
import com.example.contabilidadbackend.repo.PcgeAccountRepo;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AsientoService {

    private final AsientoRepo asientoRepo;
    private final PcgeAccountRepo pcgeRepo;

    // Guarda un asiento validando partida doble
    public Asiento guardar(Asiento a) {
        a.getLineas().forEach(l -> {
            if (pcgeRepo.findByCode(l.getAccountCode()).isEmpty()) {
                throw new IllegalArgumentException("Cuenta PCGE no válida: " + l.getAccountCode());
            }
            l.setAsiento(a);
        });

        BigDecimal debe = a.getLineas().stream().map(AsientoLinea::getDebe)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal haber = a.getLineas().stream().map(AsientoLinea::getHaber)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        a.setTotalDebe(debe);
        a.setTotalHaber(haber);
        a.setValido(debe.compareTo(haber) == 0);

        return asientoRepo.save(a);
    }

    // Plantilla automática: COMPRA
    public Asiento plantillaCompra(BigDecimal base, BigDecimal igv, String proveedorCuenta) {
        Asiento a = new Asiento();
        a.setFecha(LocalDate.now());
        a.setTipoAsiento(Asiento.TipoAsiento.NATURALEZA);
        a.setOperacion(Asiento.Operacion.COMPRA);
        a.setGlosa("Compra de mercaderías");

        AsientoLinea l1 = new AsientoLinea(); l1.setAccountCode("601"); l1.setDescripcion("Mercaderías"); l1.setDebe(base);
        AsientoLinea l2 = new AsientoLinea(); l2.setAccountCode("40111"); l2.setDescripcion("IGV Crédito Fiscal"); l2.setDebe(igv);
        AsientoLinea l3 = new AsientoLinea(); l3.setAccountCode(proveedorCuenta != null ? proveedorCuenta : "421"); l3.setDescripcion("Proveedores"); l3.setHaber(base.add(igv));

        a.setLineas(List.of(l1, l2, l3));
        return guardar(a);
    }

    // Plantilla automática: VENTA
    public Asiento plantillaVenta(BigDecimal base, BigDecimal igv, String clienteCuenta) {
        Asiento a = new Asiento();
        a.setFecha(LocalDate.now());
        a.setTipoAsiento(Asiento.TipoAsiento.NATURALEZA);
        a.setOperacion(Asiento.Operacion.VENTA);
        a.setGlosa("Venta de mercaderías");

        AsientoLinea l1 = new AsientoLinea(); l1.setAccountCode(clienteCuenta != null ? clienteCuenta : "121"); l1.setDescripcion("Clientes"); l1.setDebe(base.add(igv));
        AsientoLinea l2 = new AsientoLinea(); l2.setAccountCode("701"); l2.setDescripcion("Ventas"); l2.setHaber(base);
        AsientoLinea l3 = new AsientoLinea(); l3.setAccountCode("40111"); l3.setDescripcion("IGV por pagar"); l3.setHaber(igv);

        a.setLineas(List.of(l1, l2, l3));
        return guardar(a);
    }
}
