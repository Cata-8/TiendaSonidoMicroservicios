package cl.sonidoVivo.mensajeria.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.sonidoVivo.mensajeria.model.Mensajeria;

import java.util.List;

public interface MensajeriaRepository
        extends JpaRepository<Mensajeria, Long>{

    List<Mensajeria> findByCorreoIgnoreCaseOrderByFechaCreacionDesc(String correo);
}
