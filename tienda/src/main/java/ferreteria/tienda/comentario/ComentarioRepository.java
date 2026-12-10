package ferreteria.tienda.comentario;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComentarioRepository extends JpaRepository<Comentario, Long> {

    @EntityGraph(attributePaths = "respuestas")
    List<Comentario> findAllByOrderByCreadoEnDesc();

    @EntityGraph(attributePaths = "respuestas")
    List<Comentario> findAllByUsuarioCorreoIgnoreCaseOrderByCreadoEnDesc(String usuarioCorreo);
}
