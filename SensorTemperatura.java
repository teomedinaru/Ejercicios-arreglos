public class SensorTemperatura {
    private String idSensor;
    private double valorActual;
    private String unidad;

    public SensorTemperatura(String idSensor, double valorActual, String unidad) {
        this.idSensor = idSensor;
        this.valorActual = valorActual;
        this.unidad = unidad;
    }

    public void mostrarLectura() {
        System.out.println("Sensor ID: " + idSensor + " | Lectura: " + valorActual + " " + unidad);
    }
}