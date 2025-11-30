package com.blindajetotal.infrastructure.adapter.driven;

import com.blindajetotal.application.port.ConsultarDatosClientePort;
import com.blindajetotal.domain.model.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate; // O WebClient, idealmente en Spring Boot 3

@Service
public class ClienteHttpAdapter implements ConsultarDatosClientePort { // Implementa el Puerto
    
    private final RestTemplate restTemplate;

    public ClienteHttpAdapter(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // DTO que refleja el formato EXACTO de la API externa
    private record ClienteApiRawDTO(String buc, String name, String email) {} 

    @Override
    public Cliente obtenerCliente(BUC buc) {
        // La URL y la llamada REST: DETALLE TECNOLÓGICO
        String url = "http://api.externa.com/clientes/" + buc.valor();
        // Nota: En un entorno real, esto debería estar mockeado o apuntar a un servicio real.
        // Para que compile y no falle en runtime si no hay servicio, podríamos simularlo o dejarlo así sabiendo que fallará.
        // Dejaré el código como el usuario lo pidió, pero es importante notar que restTemplate necesita ser configurado como Bean.
        
        try {
             ClienteApiRawDTO rawData = restTemplate.getForObject(url, ClienteApiRawDTO.class);
             
             if (rawData == null) {
                 throw new RuntimeException("Cliente no encontrado en API externa");
             }
             
             // Mapeo: DTO (Infraestructura) -> Cliente (Dominio/Core)
             CorreoElectronico correo = new CorreoElectronico(rawData.email());
             return new Cliente(new BUC(rawData.buc()), rawData.name(), correo);
        } catch (Exception e) {
            // Fallback para pruebas si no hay servicio real
             throw new RuntimeException("Error al conectar con API externa: " + e.getMessage());
        }
    }
}
