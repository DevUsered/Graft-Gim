package com.example.backend.controller;

import com.example.backend.dto.VentaRequest;
import com.example.backend.service.RecepcionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/recepcion")
public class RecepcionController {

    private static final Logger log = LoggerFactory.getLogger(RecepcionController.class);

    @Autowired
    private RecepcionService recepcionService;

    @PostMapping("/cobrar")
    public ResponseEntity> procesarCobro(@RequestBody VentaRequest request) {
        ResponseEntity> res;
        try {
            recepcionService.procesarCobroRecepcion(request);
            res = ResponseEntity.ok(Map.of(
                "mensaje", "Cobro procesado, stock actualizado y accesos registrados correctamente."
            ));
        } catch (Exception e) {
            log.error("Error al procesar cobro en recepción", e);
            String mensaje = e.getMessage() != null ? e.getMessage() : "Error al procesar el cobro.";
            res = ResponseEntity.badRequest().body(Map.of("error", mensaje));
        }
        return res;
    }
}