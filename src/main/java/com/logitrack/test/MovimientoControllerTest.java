package com.logitrack.test;

import com.logitrack.dto.MovimientoDTO;
import com.logitrack.model.Movimiento;
import com.logitrack.model.MovimientoProducto;
import com.logitrack.service.MovimientoService;
import com.logitrack.security.JwtUtil;
import com.logitrack.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/movimientos")
public class MovimientoControllerTest {

    @Autowired
    private MovimientoService movimientoService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/movimientos/recientes")
    public List<MovimientoDTO> movimientosPorFechas(@RequestParam LocalDate inicio, @RequestParam LocalDate fin) {
        LocalDateTime startDateTime = inicio.atStartOfDay();
        LocalDateTime endDateTime = fin.atTime(23, 59, 59);
        return movimientoService.findByFechaBetween(startDateTime, endDateTime)
                .stream().map(this::toDto).collect(Collectors.toList());
    }
}