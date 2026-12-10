package ferreteria.tienda.comentario;

import java.util.List;
import ferreteria.tienda.security.AdminTokenVerifier;
import ferreteria.tienda.security.Identidad;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/contactos")
public class ComentarioController {
    private final ComentarioService comentarioService;
    private final AdminTokenVerifier adminTokenVerifier;

    public ComentarioController(ComentarioService comentarioService, AdminTokenVerifier adminTokenVerifier) {
        this.comentarioService = comentarioService;
        this.adminTokenVerifier = adminTokenVerifier;
    }

    @GetMapping
    @SecurityRequirement(name = "bearerAuth")
    public List<ComentarioResponse> listarTodos(
            @RequestHeader(value = "Authorization", required = false) String authorization) {
        adminTokenVerifier.requireAdmin(authorization);
        return comentarioService.listarTodos();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @SecurityRequirement(name = "bearerAuth")
    public ComentarioResponse crear(@Valid @RequestBody ComentarioRequest request,
                                    @RequestHeader(value = "Authorization", required = false) String authorization) {
        Identidad quien = adminTokenVerifier.requireUsuario(authorization);
        return comentarioService.crear(request, quien.correo());
    }

    @GetMapping("/mios")
    @SecurityRequirement(name = "bearerAuth")
    public List<ComentarioResponse> listarMios(
            @RequestHeader(value = "Authorization", required = false) String authorization) {
        Identidad quien = adminTokenVerifier.requireUsuario(authorization);
        return comentarioService.listarDeUsuario(quien.correo());
    }

    @PostMapping("/{id}/respuestas")
    @ResponseStatus(HttpStatus.CREATED)
    @SecurityRequirement(name = "bearerAuth")
    public ComentarioResponse responder(@PathVariable Long id, @Valid @RequestBody RespuestaRequest request,
                                        @RequestHeader(value = "Authorization", required = false) String authorization) {
        Identidad quien = adminTokenVerifier.requireUsuario(authorization);
        return comentarioService.responder(id, request.mensaje(), quien);
    }

    @PatchMapping("/{id}/visibilidad")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @SecurityRequirement(name = "bearerAuth")
    public void cambiarVisibilidad(@PathVariable Long id, @Valid @RequestBody VisibilidadRequest request,
                                   @RequestHeader(value = "Authorization", required = false) String authorization) {
        adminTokenVerifier.requireAdmin(authorization);
        comentarioService.cambiarVisibilidad(id, request.visible());
    }

    @PatchMapping("/{id}/archivado")
    @SecurityRequirement(name = "bearerAuth")
    public ComentarioResponse cambiarArchivado(@PathVariable Long id, @Valid @RequestBody ArchivadoRequest request,
                                               @RequestHeader(value = "Authorization", required = false) String authorization) {
        adminTokenVerifier.requireAdmin(authorization);
        return comentarioService.cambiarArchivadoAdmin(id, request.archivado());
    }
}
