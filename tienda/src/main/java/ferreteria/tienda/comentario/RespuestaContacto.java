package ferreteria.tienda.comentario;

import java.time.Instant;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "contacto_respuestas")
public class RespuestaContacto {

    public static final String ADMIN = "ADMIN";
    public static final String CLIENTE = "CLIENTE";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "contacto_id", nullable = false)
    private Comentario contacto;

    @Column(nullable = false, length = 10)
    private String autor;

    @Column(nullable = false, length = 1000)
    private String mensaje;

    @Column(nullable = false)
    private Instant creadoEn;

    protected RespuestaContacto() {
    }

    RespuestaContacto(Comentario contacto, String autor, String mensaje) {
        this.contacto = contacto;
        this.autor = autor;
        this.mensaje = mensaje;
        creadoEn = Instant.now();
    }

    public Long getId() { return id; }
    public String getAutor() { return autor; }
    public String getMensaje() { return mensaje; }
    public Instant getCreadoEn() { return creadoEn; }
}

