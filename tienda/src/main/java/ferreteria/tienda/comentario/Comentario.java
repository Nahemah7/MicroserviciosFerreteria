package ferreteria.tienda.comentario;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

@Entity
@Table(name = "contactos")
public class Comentario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 80)
    private String nombre;

    @Column(nullable = false, length = 254)
    private String correo;

    @Column(nullable = false, length = 100)
    private String titulo;

    @Column(nullable = false, length = 1000)
    private String comentario;

    @Column(nullable = false)
    private boolean visible;

    @Column(name = "archivado_admin", nullable = false)
    private boolean archivadoAdmin;

    @Column(nullable = false)
    private Instant creadoEn;
    
    @Column(length = 254)
    private String usuarioCorreo;

    @OneToMany(mappedBy = "contacto", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("creadoEn ASC, id ASC")
    private List<RespuestaContacto> respuestas = new ArrayList<>();

    protected Comentario() {
    }

    public Comentario(String nombre, String correo, String titulo, String comentario) {
        this.nombre = nombre;
        this.correo = correo;
        this.titulo = titulo;
        this.comentario = comentario;
        visible = true;
        creadoEn = Instant.now();
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getTitulo() { return titulo; }
    public String getComentario() { return comentario; }
    public boolean isVisible() { return visible; }
    public boolean isArchivadoAdmin() { return archivadoAdmin; }
    public Instant getCreadoEn() { return creadoEn; }
    public String getUsuarioCorreo() { return usuarioCorreo; }
    public List<RespuestaContacto> getRespuestas() { return respuestas; }
    public void cambiarVisibilidad(boolean visible) { this.visible = visible; }
    public void cambiarArchivadoAdmin(boolean archivado) { this.archivadoAdmin = archivado; }
    public void asociarUsuario(String correo) { this.usuarioCorreo = correo; }
    public void responder(String autor, String mensaje) {
        respuestas.add(new RespuestaContacto(this, autor, mensaje));
    }
}
