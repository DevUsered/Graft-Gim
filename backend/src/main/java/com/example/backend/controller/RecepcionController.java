package com.example.backend.controller;



import com.example.backend.dto.VentaRequest;

import com.example.backend.service.RecepcionService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;



import java.util.Map;



@RestController

@RequestMapping("/api/recepcion")

public class RecepcionController {



    private final RecepcionService recepcionService;



    public RecepcionController(RecepcionService recepcionService) {

        this.recepcionService = recepcionService;

    }



    @PostMapping("/cobrar")

    public ResponseEntity<Map<String, String>> procesarCobro(@Valid @RequestBody VentaRequest request) {

        try {

            recepcionService.procesarCobroRecepcion(request);

            return ResponseEntity.ok(Map.of(

                "mensaje", "Cobro procesado, stock actualizado y accesos registrados correctamente."

            ));

        } catch (IllegalArgumentException | IllegalStateException e) {

            return ResponseEntity.badRequest().body(Map.of(

                "error", e.getMessage()

            ));

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(

                "error", "Ocurrió un error interno al procesar el cobro."

            ));

        }

    }

}