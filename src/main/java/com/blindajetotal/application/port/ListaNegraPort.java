package com.blindajetotal.application.port;

import com.blindajetotal.domain.model.CorreoElectronico;

public interface ListaNegraPort {
    boolean esCorreoBloqueado(CorreoElectronico email);
}
