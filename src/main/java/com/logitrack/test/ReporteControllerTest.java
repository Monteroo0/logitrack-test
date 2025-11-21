package com.logitrack.test;

import com.logitrack.service.ReporteService;
import com.logitrack.repository.MovimientoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/reportes")
public class ReporteControllerTest {
    @Autowired
    private ReporteService reporteService;

    @Autowired
    private MovimientoRepository movimientoRepository;

    @GetMapping("/reportes/movimientos")
    public List<MovimientoDTO> getTipo() {
        return reporteService.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }
}