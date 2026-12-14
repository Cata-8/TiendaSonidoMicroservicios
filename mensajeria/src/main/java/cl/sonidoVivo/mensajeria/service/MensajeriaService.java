package cl.sonidoVivo.mensajeria.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import cl.sonidoVivo.mensajeria.model.Mensajeria;
import cl.sonidoVivo.mensajeria.repository.MensajeriaRepository;

@Service 
public class MensajeriaService {
    private final MensajeriaRepository repository;

    public MensajeriaService(MensajeriaRepository repository){
        this.repository = repository;
    }

    public Mensajeria guardar(Mensajeria contacto){
        contacto.setId(null);
        contacto.setEstado("PENDIENTE");
        contacto.setRespuesta(null);          // nuevo
        contacto.setFechaRespuesta(null);     // nuevo
        return repository.save(contacto);
    }

    public Mensajeria responder(Long id, String respuesta){
        Mensajeria mensaje = buscar(id);

        if (mensaje.getRespuesta() != null) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Este mensaje ya fue respondido");
        }

        mensaje.setRespuesta(respuesta.trim());
        mensaje.setFechaRespuesta(LocalDateTime.now());
        mensaje.setEstado("LEIDO");           // el único lugar donde cambia a LEIDO
        return repository.save(mensaje);
    }

    public List<Mensajeria> listar(){
        return repository.findAll();
    }

    public Mensajeria buscar(Long id){
        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "No existe el mensaje " + id));
    }


    public void eliminar(Long id){
        buscar(id); // 404 si no existe
        repository.deleteById(id);
    }

    public List<Mensajeria> listarPorCorreo(String correo){
        return repository.findByCorreoIgnoreCaseOrderByFechaCreacionDesc(correo);
    }
}
