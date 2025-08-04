package com.gestordestudos.repository;

import com.gestordestudos.model.Simulado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SimuladoRepository extends JpaRepository<Simulado, Long> {
    List<Simulado> findByUsuarioId(Long usuarioId);
}
