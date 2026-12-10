package ferreteria.tienda.comentario;

import java.time.Instant;

public record RespuestaResponse(Long id, String autor, String mensaje, Instant creadoEn) {

    public static RespuestaResponse desde(RespuestaContacto respuesta) {
        return new RespuestaResponse(respuesta.getId(), respuesta.getAutor(), respuesta.getMensaje(),
                respuesta.getCreadoEn());
    }
}

