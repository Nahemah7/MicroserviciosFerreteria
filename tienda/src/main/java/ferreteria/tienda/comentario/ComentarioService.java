package ferreteria.tienda.comentario;

import java.util.List;
import ferreteria.tienda.security.Identidad;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ComentarioService {
    private final ComentarioRepository comentarioRepository;

    public ComentarioService(ComentarioRepository comentarioRepository) {
        this.comentarioRepository = comentarioRepository;
    }

    @Transactional(readOnly = true)
    public List<ComentarioResponse> listarTodos() {
        return comentarioRepository.findAllByOrderByCreadoEnDesc()
                .stream().map(ComentarioResponse::desde).toList();
    }

    @Transactional(readOnly = true)
    public List<ComentarioResponse> listarDeUsuario(String correoUsuario) {
        return comentarioRepository.findAllByUsuarioCorreoIgnoreCaseOrderByCreadoEnDesc(correoUsuario)
                .stream().map(ComentarioResponse::desde).toList();
    }

    @Transactional
    public ComentarioResponse crear(ComentarioRequest request, String correoUsuario) {
        Comentario contacto = new Comentario(
                request.nombre().trim(), correoUsuario.trim(), request.titulo().trim(), request.comentario().trim());
        contacto.asociarUsuario(correoUsuario.trim());
        return ComentarioResponse.desde(comentarioRepository.save(contacto));
    }

    @Transactional
    public ComentarioResponse responder(Long id, String mensaje, Identidad quien) {
        Comentario contacto = comentarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Contacto no encontrado"));

        String autor;
        if (quien.esAdmin()) {
            autor = RespuestaContacto.ADMIN;
        } else if (contacto.getUsuarioCorreo() != null
                && contacto.getUsuarioCorreo().equalsIgnoreCase(quien.correo())) {
            autor = RespuestaContacto.CLIENTE;
            contacto.cambiarArchivadoAdmin(false);
        } else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No puedes responder este mensaje");
        }

        contacto.responder(autor, mensaje.trim());
        return ComentarioResponse.desde(comentarioRepository.saveAndFlush(contacto));
    }

    @Transactional
    public void cambiarVisibilidad(Long id, boolean visible) {
        Comentario contacto = comentarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Contacto no encontrado"));
        contacto.cambiarVisibilidad(visible);
    }

    @Transactional
    public ComentarioResponse cambiarArchivadoAdmin(Long id, boolean archivado) {
        Comentario contacto = comentarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Contacto no encontrado"));
        contacto.cambiarArchivadoAdmin(archivado);
        return ComentarioResponse.desde(comentarioRepository.saveAndFlush(contacto));
    }

}
