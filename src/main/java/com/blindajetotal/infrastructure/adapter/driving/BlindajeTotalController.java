package com.blindajetotal.infrastructure.adapter.driving;

import com.blindajetotal.application.port.ConsultarBlindajeTotalPort;
import com.blindajetotal.domain.model.BUC;
import com.blindajetotal.infrastructure.dto.ResultadoClienteResponseDTO;
import com.blindajetotal.application.dto.ResultadoClienteDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController // Mapeo HTTP
@RequestMapping("/v1/blindajetotal")
public class BlindajeTotalController {

    // Inyectamos el Puerto de Entrada. No sabemos (ni nos importa) quién lo implementa.
    private final ConsultarBlindajeTotalPort port; 

    public BlindajeTotalController(ConsultarBlindajeTotalPort port) {
        this.port = port;
    }

    @GetMapping("/cliente/{buc}")
    public ResponseEntity<ResultadoClienteResponseDTO> consultarBlindaje(@PathVariable String buc) {
        try {
            // 1. Traducción de la petición (String HTTP -> BUC Value Object de Dominio)
            BUC bucDomain = new BUC(buc);

            // 2. Llamada al Core
            ResultadoClienteDTO resultadoCore = port.consultar(bucDomain);

            // 3. Mapeo de la respuesta (DTO interno -> DTO de respuesta HTTP)
            ResultadoClienteResponseDTO response = new ResultadoClienteResponseDTO(
                resultadoCore.buc(),
                resultadoCore.nombre(),
                resultadoCore.estaEnListaNegra(),
                resultadoCore.puedeVenderSeguro()
            );

            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {
            // Un ejemplo simple de manejo de error del VO
            return ResponseEntity.badRequest().body(new ResultadoClienteResponseDTO(buc, "Error", false, false));
        }
    }
}
