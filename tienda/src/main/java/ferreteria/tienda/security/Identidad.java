package ferreteria.tienda.security;

public record Identidad(String correo, String rol) {

    public boolean esAdmin() {
        return "Administrador".equalsIgnoreCase(rol);
    }
}