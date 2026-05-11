public class Usuario {
    private String nombreUsuario;
    private String correo;
    private String contrasena;

    public Usuario(String nombreUsuario, String correo, String contrasena) {
        this.nombreUsuario = nombreUsuario;
        this.correo = correo;
        setContrasena(contrasena); 
    }

    public void setContrasena(String contrasena) {
        if (contrasena.length() >= 8) {
            this.contrasena = contrasena;
        } else {
            System.out.println("ADVERTENCIA: La contrasena debe tener al menos 8 caracteres.");
        }
    }

    public void mostrarDatos() {
        System.out.println("Usuario: " + nombreUsuario + " | Correo: " + correo);
    }
}