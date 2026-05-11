public class Motor {
    private boolean encendido;
    private int velocidad;

    public Motor() {
        this.encendido = false;
        this.velocidad = 0;
    }

    public void encender() { this.encendido = true; }
    
    public void ajustarVelocidad(int nuevaVelocidad) {
        if (nuevaVelocidad >= 0 && nuevaVelocidad <= 100) {
            this.velocidad = nuevaVelocidad;
        } else {
            System.out.println("Error: Velocidad fuera de rango.");
        }
    }

    public void mostrarEstado() {
        String est = (encendido) ? "ENCENDIDO" : "APAGADO";
        System.out.println("Motor: " + est + " | Velocidad: " + velocidad);
    }
}