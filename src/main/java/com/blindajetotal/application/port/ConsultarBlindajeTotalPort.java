package com.blindajetotal.application.port;

import com.blindajetotal.domain.model.BUC;
import com.blindajetotal.application.dto.ResultadoClienteDTO; // DTO interno del Core

public interface ConsultarBlindajeTotalPort {
    ResultadoClienteDTO consultar(BUC buc);
}
