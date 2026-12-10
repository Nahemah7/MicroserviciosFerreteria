ALTER TABLE contactos
    ADD COLUMN usuario_correo VARCHAR(254) NULL;

CREATE INDEX idx_contactos_usuario_correo ON contactos (usuario_correo);

CREATE TABLE contacto_respuestas (
    id BIGINT NOT NULL AUTO_INCREMENT,
    contacto_id BIGINT NOT NULL,
    autor VARCHAR(10) NOT NULL,
    mensaje VARCHAR(1000) NOT NULL,
    creado_en DATETIME(6) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_contacto_respuestas_contacto
        FOREIGN KEY (contacto_id) REFERENCES contactos (id) ON DELETE CASCADE
);

CREATE INDEX idx_contacto_respuestas_contacto ON contacto_respuestas (contacto_id, creado_en);
