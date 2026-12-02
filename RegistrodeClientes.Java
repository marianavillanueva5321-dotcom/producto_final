// Arreglos Registro de informacion de los clientes
    static final int MAX = 50;
    static String[] nombres = new String[MAX];
    static String[] fechas = new String[MAX];
    static double[] totales = new double[MAX];
    static int totalClientes = 0; 

// Contador y Guardado de Clientes registrados

    static boolean guardarCliente(String nombre, String fecha, double total) {
    if (totalClientes >= MAX) {
        return false;
    }
    nombres[totalClientes] = nombre;
    fechas[totalClientes] = fecha;
    totales[totalClientes] = total;
    totalClientes++;
    return true;
}

// Busqueda de Cliente

static int buscarCliente(String nombreBuscado) {
    nombreBuscado = nombreBuscado.trim();
    for (int i = 0; i < totalClientes; i++) {
        if (nombres[i].equalsIgnoreCase(nombreBuscado)) {
            return i;
        }
    }
    return -1;
} 

// LLamado a Guardado de cliente
                        boolean guardado = guardarCliente(nombreCliente, fechaCita, totalPagar);
                        if (!guardado) {
                            System.out.println("No hay espacio para más clientes");
                        } else {

//Nuevo Case Añadido
              case 5:
                System.out.println("Nombre a buscar");
                String nombreBuscado = scanner.nextLine();
                int posicion = buscarCliente(nombreBuscado);
                
                if (posicion == -1) {
                    System.out.println("Cliente no encontrado");
                } else {
                    System.out.println("Cliente: " + nombres[posicion]);
                    System.out.println("Fecha: " + fechas[posicion]);
                    System.out.println("Total: $" + totales[posicion]);
                }
                    break;