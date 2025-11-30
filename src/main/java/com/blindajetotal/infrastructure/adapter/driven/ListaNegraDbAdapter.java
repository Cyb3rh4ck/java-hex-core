package com.blindajetotal.infrastructure.adapter.driven;

import com.blindajetotal.application.port.ListaNegraPort;
import com.blindajetotal.domain.model.CorreoElectronico;
import org.springframework.stereotype.Repository; 
import org.springframework.jdbc.core.JdbcTemplate; // Ejemplo de tecnología DB

@Repository
public class ListaNegraDbAdapter implements ListaNegraPort { // Implementa el Puerto

    private final JdbcTemplate jdbcTemplate; // Detalle tecnológico de la DB

    public ListaNegraDbAdapter(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public boolean esCorreoBloqueado(CorreoElectronico email) {
        // La consulta SQL: DETALLE TECNOLÓGICO
        String sql = "SELECT COUNT(*) FROM lista_negra WHERE email = ?";
        try {
            Integer count = jdbcTemplate.queryForObject(sql, Integer.class, email.email());
            return count != null && count > 0;
        } catch (Exception e) {
             // Fallback para que no rompa si no hay DB configurada
             return false;
        }
    }
}
