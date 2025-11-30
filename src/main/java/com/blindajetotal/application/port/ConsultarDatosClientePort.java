package com.blindajetotal.application.port;

import com.blindajetotal.domain.model.BUC;
import com.blindajetotal.domain.model.Cliente;

public interface ConsultarDatosClientePort {
    Cliente obtenerCliente(BUC buc);
}
