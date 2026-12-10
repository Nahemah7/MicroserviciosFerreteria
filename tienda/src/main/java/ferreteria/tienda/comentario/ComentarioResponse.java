package ferreteria.tienda.comentario;

import java.time.Instant;
import java.util.List;

public record ComentarioResponse(
        Long id, String nombre, String correo, String titulo, String comentario, boolean visible, boolean archivadoAdmin, Instant creadoEn,
        boolean registrado, List<RespuestaResponse> respuestas) {

    public static ComentarioResponse desde(Comentario contacto) {
        return new ComentarioResponse(contacto.getId(), contacto.getNombre(), contacto.getCorreo(),
                contacto.getTitulo(), contacto.getComentario(), contacto.isVisible(), contacto.isArchivadoAdmin(), contacto.getCreadoEn(),
                contacto.getUsuarioCorreo() != null,
                contacto.getRespuestas().stream().map(RespuestaResponse::desde).toList());
    }
}
