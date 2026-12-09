import java.util.Scanner;

public class Main {

    static String[][] matrizEspacios = new String[5][5];
    static String[] tiposPermitidos = {"A", "M"};
    static int[] contadoresVehiculos = {0, 0};
    static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        
        for (int fila = 0; fila < 5; fila++) {
            for (int col = 0; col < 5; col++) {
                matrizEspacios[fila][col] = "L";
            }
        }

      
        ejecutarMenuPrincipal();
    }

    public static void ejecutarMenuPrincipal() {
        int seleccion;
        do {
            System.out.println(" CONTROL DE ESTACIONAMIENTO ");
            System.out.println("1. Asignar espacio a vehículo");
            System.out.println("2. Consultar mapa de espacios");
            System.out.println("3. Liberar un espacio ocupado");
            System.out.println("4. Mostrar resumen estadístico");
            System.out.println("5. Finalizar programa");
            System.out.print("Elija una opción: ");
            seleccion = entrada.nextInt();
            entrada.nextLine();

            switch (seleccion) {
                case 1:
                    asignarEspacio();
                    break;
                case 2:
                    consultarMapa();
                    break;
                case 3:
                    liberarPosicion();
                    break;
                case 4:
                    mostrarResumen();
                    break;
                case 5:
                    System.out.println("Sistema cerrado. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción incorrecta. Intente nuevamente.");
            }
        } while (seleccion != 5);
    }
    public static void asignarEspacio() {
        System.out.print("Tipo de vehículo (A = Auto, M = Moto): ");
        String tipoIngresado = entrada.nextLine().toUpperCase();

        boolean esValido = false;
        for (String t : tiposPermitidos) {
            if (t.equals(tipoIngresado)) {
                esValido = true;
                break;
            }
        }

        if (!esValido) {
            System.out.println("Tipo no permitido. Solo se aceptan A o M.");
            return;
        }

        boolean espacioAsignado = false;
        for (int i = 0; i < 5 && !espacioAsignado; i++) {
            for (int j = 0; j < 5 && !espacioAsignado; j++) {
                if (matrizEspacios[i][j].equals("L")) {
                    matrizEspacios[i][j] = tipoIngresado;
                    espacioAsignado = true;

                    if (tipoIngresado.equals("A")) {
                        contadoresVehiculos[0]++;
                    } else {
                        contadoresVehiculos[1]++;
                    }

                    System.out.println("Vehículo ubicado correctamente en [" + i + "][" + j + "]");
                }
            }
        }

        if (!espacioAsignado) {
            System.out.println("No quedan espacios libres.");
        }
    }
    public static void consultarMapa() {
        System.out.println("MAPA DEL ESTACIONAMIENTO");
        System.out.println("L = Libre | A = Automóvil | M = Motocicleta");

        System.out.print("    ");
        for (int j = 0; j < 5; j++) {
            System.out.print(" C" + j + " ");
        }
        System.out.println();

        for (int i = 0; i < 5; i++) {
            System.out.print("F" + i + "  ");
            for (int j = 0; j < 5; j++) {
                System.out.print(" " + matrizEspacios[i][j] + "  ");
            }
            System.out.println();
        }
    }
    public static void liberarPosicion() {
        consultarMapa();
        System.out.print("Fila del espacio a liberar (0-4): ");
        int fila = entrada.nextInt();
        System.out.print("Columna del espacio a liberar (0-4): ");
        int col = entrada.nextInt();
        entrada.nextLine();

        if (fila < 0 || fila > 4 || col < 0 || col > 4) {
            System.out.println("Coordenadas fuera de rango.");
            return;
        }

        if (matrizEspacios[fila][col].equals("L")) {
            System.out.println("Ese espacio ya está disponible.");
        } else {
            String tipoActual = matrizEspacios[fila][col];
            matrizEspacios[fila][col] = "L";

            if (tipoActual.equals("A")) {
                contadoresVehiculos[0]--;
            } else if (tipoActual.equals("M")) {
                contadoresVehiculos[1]--;
            }

            System.out.println("Espacio [" + fila + "][" + col + "] liberado con éxito.");
        }
    }

    public static void mostrarResumen() {
        int disponibles = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (matrizEspacios[i][j].equals("L")) {
                    disponibles++;
                }
            }
        }

        System.out.println("RESUMEN ESTADÍSTICO");
        System.out.println("Espacios libres: " + disponibles);
        System.out.println("Automóviles: " + contadoresVehiculos[0]);
        System.out.println("Motocicletas: " + contadoresVehiculos[1]);
        System.out.println("Total vehículos: " + (contadoresVehiculos[0] + contadoresVehiculos[1]));
    }


  
}