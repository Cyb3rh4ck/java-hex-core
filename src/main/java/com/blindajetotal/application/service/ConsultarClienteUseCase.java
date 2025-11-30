package com.blindajetotal.application.service;

import com.blindajetotal.application.port.*;
import com.blindajetotal.domain.model.BUC;
import com.blindajetotal.domain.model.Cliente;
import com.blindajetotal.application.dto.ResultadoClienteDTO;
import org.springframework.stereotype.Service;

@Service // Spring Boot reconoce esto como un bean de servicio
public class ConsultarClienteUseCase implements ConsultarBlindajeTotalPort {

    private final ConsultarDatosClientePort datosClientePort;
    private final ListaNegraPort listaNegraPort;

    // Inyección de Dependencia por Constructor (Best Practice de Spring 3)
    public ConsultarClienteUseCase(
        ConsultarDatosClientePort datosClientePort, 
        ListaNegraPort listaNegraPort) {
        this.datosClientePort = datosClientePort;
        this.listaNegraPort = listaNegraPort;
    }

    @Override
    public ResultadoClienteDTO consultar(BUC buc) {
        // 1. Obtiene el modelo de Dominio puro a través del Puerto.
        Cliente cliente = datosClientePort.obtenerCliente(buc);

        // 2. Valida la Lista Negra a través del Puerto.
        boolean estaEnListaNegra = listaNegraPort.esCorreoBloqueado(cliente.getCorreoElectronico());

        // 3. Lógica central del negocio.
        boolean puedeVenderSeguro = !estaEnListaNegra && !cliente.esVendedorPotencialAltoRiesgo();

        // 4. Retorna el resultado en un DTO interno (record).
        return new ResultadoClienteDTO(
            cliente.getBuc().valor(),
            cliente.getNombre(),
            estaEnListaNegra,
            puedeVenderSeguro
        );
    }
}
