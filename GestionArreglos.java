import java.util.Scanner;

public class GestionArreglos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int MAX = 5; 
        
        System.out.println("--- DEBER: EJERCICIOS ARREGLOS ---");

        // 1. ARREGLO COMPLETO (Recorrido con .length)
        // Basado en la Clase Usuario [cite: 3, 4]
        System.out.println("\n>> Usuarios (Arreglo Completo)");
        Usuario[] listaU = new Usuario[2]; 
        for (int i = 0; i < listaU.length; i++) {
            System.out.println("Registro de usuario " + (i + 1) + ":");
            System.out.print("Nombre: ");
            String n = sc.nextLine();
            System.out.print("Email: ");
            String e = sc.nextLine();
            System.out.print("Password: ");
            String p = sc.nextLine();
            // La validacion de 8 caracteres ocurre dentro del objeto [cite: 5]
            listaU[i] = new Usuario(n, e, p);
        }
        
        System.out.println("\nMostrando lista de usuarios registrados:");
        for (int i = 0; i < listaU.length; i++) {
            listaU[i].mostrarDatos(); // No muestra contrasenas [cite: 7]
        }

        // 2. INGRESO UNO POR UNO
        // Basado en Clase SensorTemperatura [cite: 35, 36]
        System.out.println("\n>> Sensores (Ingreso 1 a 1)");
        SensorTemperatura[] sensores = new SensorTemperatura[MAX];
        int indiceS = 0;
        
        if (indiceS < MAX) {
            System.out.print("ID Sensor: ");
            String idS = sc.nextLine();
            
            double val = 0;
            boolean valorValido = false;
            // Validacion para evitar el error de letras en lugar de numeros
            while (!valorValido) {
                try {
                    System.out.print("Valor de temperatura: ");
                    val = Double.parseDouble(sc.nextLine());
                    valorValido = true;
                } catch (NumberFormatException ex) {
                    System.out.println("ERROR: Ingrese un numero valido (use punto para decimales).");
                }
            }
            sensores[indiceS++] = new SensorTemperatura(idS, val, "C");
            System.out.println("Sensor guardado en posicion " + (indiceS - 1));
        }

        // Consulta de indice especifico
        boolean indiceCorrecto = false;
        while (!indiceCorrecto) {
            try {
                System.out.print("Indice a consultar (0 a " + (indiceS - 1) + "): ");
                int pos = Integer.parseInt(sc.nextLine());
                if (pos >= 0 && pos < indiceS) {
                    sensores[pos].mostrarLectura(); // [cite: 38]
                    indiceCorrecto = true;
                } else {
                    System.out.println("Ese indice no tiene datos.");
                    indiceCorrecto = true; 
                }
            } catch (NumberFormatException ex) {
                System.out.println("ERROR: El indice debe ser un numero entero.");
            }
        }

        // 3. INGRESO CANTIDAD X
        // Basado en Clase ProductoDigital [cite: 100, 101, 102, 103]
        System.out.println("\n>> Productos (Cantidad X)");
        ProductoDigital[] tienda = new ProductoDigital[MAX];
        int indiceP = 0;
        
        int cant = 0;
        boolean cantValida = false;
        while (!cantValida) {
            try {
                System.out.print("¿Cuantos productos desea registrar?: ");
                cant = Integer.parseInt(sc.nextLine());
                cantValida = true;
            } catch (NumberFormatException ex) {
                System.out.println("ERROR: Ingrese una cantidad entera.");
            }
        }

        if ((indiceP + cant) <= MAX) {
            for (int i = 0; i < cant; i++) {
                System.out.println("Producto " + (i + 1) + ":");
                System.out.print("Nombre: ");
                String nomP = sc.nextLine();
                
                double preP = 0;
                int stP = 0;
                boolean datosPValidos = false;
                while (!datosPValidos) {
                    try {
                        System.out.print("Precio: ");
                        preP = Double.parseDouble(sc.nextLine());
                        System.out.print("Stock: ");
                        stP = Integer.parseInt(sc.nextLine());
                        datosPValidos = true;
                    } catch (NumberFormatException ex) {
                        System.out.println("ERROR: Precio o stock no validos. Reintente.");
                    }
                }
                // La clase valida que sean positivos [cite: 112]
                tienda[indiceP++] = new ProductoDigital(nomP, preP, stP); 
            }
        } else {
            System.out.println("Error: No hay espacio para esa cantidad.");
        }

        // 4. OPERACION ESPECIFICA (Motor)
        // Basado en Clase Motor [cite: 55, 56]
        System.out.println("\n>> Operacion Motor");
        Motor[] motores = new Motor[2];
        motores[0] = new Motor();
        motores[1] = new Motor();
        
        boolean motorOk = false;
        while (!motorOk) {
            try {
                System.out.print("Seleccione motor (0 o 1): ");
                int sel = Integer.parseInt(sc.nextLine());
                if (sel >= 0 && sel < motores.length) {
                    motores[sel].encender();
                    
                    System.out.print("Ingrese velocidad para el motor " + sel + ": ");
                    int vel = Integer.parseInt(sc.nextLine());
                    
                    // La clase valida limites 0-100 [cite: 57]
                    motores[sel].ajustarVelocidad(vel); 
                    motores[sel].mostrarEstado(); // [cite: 56, 58]
                    motorOk = true;
                } else {
                    System.out.println("Motor no existe.");
                    motorOk = true;
                }
            } catch (NumberFormatException ex) {
                System.out.println("ERROR: Seleccion invalida.");
            }
        }
        
        System.out.println("\n--- Tarea completada con exito ---");
    }
}