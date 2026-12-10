package ferreteria.tienda.comentario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RespuestaRequest(@NotBlank @Size(max = 1000) String mensaje) {
}
