
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.Scanner;

public class producto_final {

    static Scanner scanner = new Scanner(System.in);
//Para que el programa acceda al archivo y guarde copia
    static final String ARCHIVO = "infoCliente" + File.separator + "ArchivoClientes.txt";
// Nombres de los servicios
    static String[] servicios = {"Corte de cabello", "Shampoo especial","Tinte de cabello", "Peinado"};

// Acumuladores del cliente actual
    static int cantidadCortes = 0;
    static int cantidadShampoos = 0;
    static int cantidadTintes = 0;
    static int cantidadPeinados = 0;
    static double subtotal = 0;

// Arreglos Registro de informacion de los clientes
    static final int MAX = 50;
    static String[] nombres = new String[MAX];
    static String[] fechas = new String[MAX];
    static double[] totales = new double[MAX];
    static int totalClientes = 0; 

// Lectura segura de enteros (punto 6)
    static int leerEntero() {
        while (!scanner.hasNextInt()) {
            System.out.print("Por favor, ingresa un número válido: ");
            scanner.next();          // tira la palabra inválida
        }
        int numero = scanner.nextInt();
        scanner.nextLine();          // limpia el Enter que queda en el buffer
        return numero;
    }

// El menu
    static void mostrarMenu() {
        System.out.println("===== ESTETICA DOÑA GERTRUDIS CHAN =====");
        System.out.println("1.- Registrar cliente");
        System.out.println("2.- Menú de servicios");
        System.out.println("3.- Pagar");
        System.out.println("4.- Reporte");
        System.out.println("5.- Busqueda de Clientes");
        System.out.println("6.- Ordenar clientes por nombre");
        System.out.println("7.- Salir");
        System.out.print("Elige una opción: ");
    }

// Parte de clientes
    static String registrarCliente() {
        String nombreCliente;

        System.out.println("===== REGISTRO DE CLIENTE =====");
        do {
            System.out.print("Ingrese su nombre: ");
            nombreCliente = scanner.nextLine().trim();
            if (nombreCliente.isEmpty()) {
                System.out.println("El nombre no puede quedar vacío.");
            }
        } while (nombreCliente.isEmpty());

        return nombreCliente;
    }

    static String pedirFecha() {
        String fechaCita;
        boolean valida;
        do {
            System.out.print("Ingrese la fecha (dia/mes/año): ");
            fechaCita = scanner.nextLine().trim();
            String[] partes = fechaCita.split("/");
            valida = partes.length == 3
                && partes[0].matches("\\d{2}")
                && partes[1].matches("\\d{2}")
                && partes[2].matches("\\d{4}");

            if (!valida) {
                System.out.println("Fecha no es correcta. Usa el (formato dd/mm/aaaa)");
            }
        } while (!valida);

        return fechaCita;
    }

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

// Ordenamiento básico: clientes por nombre 
    static void ordenarClientesPorNombre() {
        for (int i = 0; i < totalClientes - 1; i++) {
            for (int j = 0; j < totalClientes - 1 - i; j++) {
                if (nombres[j].compareToIgnoreCase(nombres[j + 1]) > 0) {

                    String tempNombre = nombres[j];
                    nombres[j] = nombres[j + 1];
                    nombres[j + 1] = tempNombre;

                    String tempFecha = fechas[j];
                    fechas[j] = fechas[j + 1];
                    fechas[j + 1] = tempFecha;

                    double tempTotal = totales[j];
                    totales[j] = totales[j + 1];
                    totales[j + 1] = tempTotal;
                }
            }
        }
    }

    static void mostrarClientesOrdenados() {
        if (totalClientes == 0) {
            System.out.println("No hay clientes registrados");
            return;
        }
        ordenarClientesPorNombre();
        System.out.println("===== CLIENTES ORDENADOS POR NOMBRE =====");
        for (int i = 0; i < totalClientes; i++) {
            System.out.println((i + 1) + ".- " + nombres[i] + " | " + fechas[i] + " | $" + totales[i]);
        }
    }

// Servicios
    static int precioServicio(int opcion) {
        int precio = 0;

        switch (opcion) {
            case 1:
                precio = 200;
                break;
            case 2:
                precio = 92;
                break;
            case 3:
                precio = 350;
                break;
            case 4:
                precio = 150;
                break;
        }

        return precio;
    }

    static void mostrarServicios() {
        System.out.println("===== SERVICIOS =====");
        for (int i = 0; i < servicios.length; i++) {
            System.out.println((i + 1) + ".- " + servicios[i] + "  $" + precioServicio(i + 1));
        }
        System.out.println("5.- Volver al menu principal");
        System.out.print("Elige una opción: ");
    }

    static double agregarServicio(int opcionServicio, int cantidad, double subtotal) {
        return subtotal + (precioServicio(opcionServicio) * cantidad);
    }

    static void menuServicios() {
        int opcionServicio;
        int cantidad;

        do {
            mostrarServicios();

            opcionServicio = leerEntero();

            if (opcionServicio >= 1 && opcionServicio <= 4) {

                System.out.print("¿Cuantos? ");
                cantidad = leerEntero();

                while (cantidad <= 0) {
                    System.out.print("Debe ser mayor que 0, vuelve a intentarlo ");
                    cantidad = leerEntero();
                }

                subtotal = agregarServicio(opcionServicio, cantidad, subtotal);

                switch (opcionServicio) {
                    case 1:
                        cantidadCortes += cantidad;
                        break;
                    case 2:
                        cantidadShampoos += cantidad;
                        break;
                    case 3:
                        cantidadTintes += cantidad;
                        break;
                    case 4:
                        cantidadPeinados += cantidad;
                        break;
                }

                System.out.println("Subtotal actual: $" + subtotal);

            } else if (opcionServicio == 5) {
                System.out.println("Regresando al menú principal...");
            } else {
                System.out.println("Opción no válida, elige entre 1 y 5");
            }

        } while (opcionServicio != 5);
    }

// Calculos
    static String pedirCupon() {
    String cupon;
    do{
        System.out.println("¿Tiene cupon? (si/no)");
        cupon = scanner.nextLine().trim();
        if (!cupon.equalsIgnoreCase("si") && !cupon.equalsIgnoreCase("no")) {
            System.out.println("Respuesta no válida. Escribe si o no");
        }
    } while (!cupon.equalsIgnoreCase("si") && !cupon.equalsIgnoreCase("no"));
    return cupon;
    } 

    static double calcularDescuento(double subtotal, String cupon) {
        double descuento;
        if (cupon.trim().equalsIgnoreCase("si")) {
            descuento = 90;
        } else {
            descuento = 0;
        }
        return descuento;
    }

    static double calcularIVA(double subtotal, double descuento) {
        double iva = (subtotal - descuento) * 0.16;
        return iva;
    }

    static double calcularTotal(double subtotal, double descuento, double iva) {
        double totalPagar = subtotal - descuento + iva;
        return totalPagar;
    }
 // Guardar información en un archivo
static void guardarEnArchivo() {
    try (PrintWriter escritor = new PrintWriter(new FileWriter(ARCHIVO))) {
        for (int i = 0; i < totalClientes; i++) {
            escritor.println(nombres[i] + "|" + fechas[i] + "|" + totales[i]);
        }
    } catch (IOException e) {
        System.out.println("No se guardo en el archivo: " + e.getMessage());
    }
}
      // Lee el archivo y carga los clientes en los arreglos y devuelve cuantos hay en total.
    static int cargarDesdeArchivo() {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            return 0;
        }
        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null && totalClientes < MAX) {
            String[] partes = linea.split("\\|");
            if (partes.length != 3) {
                continue; // linea con formato incorrecto
            }
            double total;
            try {
                total = Double.parseDouble(partes[2]);
            } catch (NumberFormatException e) {
                continue; // total dañado
            }
                guardarCliente(partes[0], partes[1], total);
        }
    } catch (IOException e) {
            System.out.println("No se pudo leer el archivo: " + e.getMessage());
    }
        return totalClientes;
   }
    static int pedirFormaPago() {
        int opcionPago;
        do {
            System.out.println("===== FORMA DE PAGO =====");
            System.out.println("1.- Tarjeta");
            System.out.println("2.- Efectivo");
            opcionPago = leerEntero();

            if (opcionPago != 1 && opcionPago != 2) {
                System.out.println("Opción no válida, elige 1 o 2");
            }
        } while (opcionPago != 1 && opcionPago != 2);
        return opcionPago;
    }

// reporte
    static void imprimirReporte(String nombreCliente, String fechaCita,
            int cantidadCortes, int cantidadShampoos,
            int cantidadTintes, int cantidadPeinados,
            double subtotal, double descuento, double iva,
            double totalPagar, int opcionPago) {

        System.out.println("===== ESTETICA DOÑA GERTRUDIS CHAN =====");
        System.out.println("Ticket de servicio");
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Fecha: " + fechaCita);
        System.out.println("Cortes de cabello: " + cantidadCortes);
        System.out.println("Shampoos especiales: " + cantidadShampoos);
        System.out.println("Tintes de cabello: " + cantidadTintes);
        System.out.println("Peinados: " + cantidadPeinados);
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Descuento: $" + descuento);
        System.out.println("IVA (16%): $" + iva);
        System.out.println("Total a pagar: $" + totalPagar);

        if (opcionPago == 1) {
            System.out.println("Forma de pago: Tarjeta");
        } else if (opcionPago == 2) {
            System.out.println("Forma de pago: Efectivo");
        }
    }

// salir
    static void mostrarDespedida() {
        System.out.println("¡Gracias por visitar Estética Doña Gertrudis Chan!");
    }

// main
    public static void main(String[] args) {

        int opcion = 0;
        boolean pagado = false;
        boolean clienteRegistrado = false;

        String nombreCliente = "";
        String fechaCita = "";
        String cupon = "";

        // Copia del ticket pagado (para el reporte)
        int ticketCortes = 0;
        int ticketShampoos = 0;
        int ticketTintes = 0;
        int ticketPeinados = 0;
        double ticketSubtotal = 0;

        double descuento = 0;
        double iva = 0;
        double totalPagar = 0;
        int opcionPago = 0;

//carga los datos y los muestra
        int recuperados = cargarDesdeArchivo();
        if (recuperados > 0) {
            System.out.println("Se recuperaron " + recuperados + " cliente(s) del archivo " + ARCHIVO + "\n");
        }

        do {
            mostrarMenu();
            opcion = leerEntero();

            switch (opcion) {

                case 1:
                    nombreCliente = registrarCliente();
                    fechaCita = pedirFecha();
                    pagado = false;
                    clienteRegistrado = true;

                    // Reiniciar acumuladores
                    subtotal = 0;
                    cantidadCortes = 0;
                    cantidadShampoos = 0;
                    cantidadTintes = 0;
                    cantidadPeinados = 0;

                    System.out.println("Datos del cliente registrados\n");
                    break;

                case 2:
                    if (!clienteRegistrado) {
                        System.out.println("Primero debes registrar un cliente");
                    } else if (pagado) {
                        System.out.println("Este ticket ya está pagado. Registra un cliente nuevo.");
                    } else {
                        menuServicios();
                    }
                    break;

                case 3:
                    if (!clienteRegistrado) {
                        System.out.println("Primero debes registrar un cliente");
                    } else if (pagado) {
                        System.out.println("Este ticket ya está pagado. Registra un cliente nuevo para empezar otro.");
                    } else if (subtotal == 0) {
                        System.out.println("Primero debes elegir al menos un servicio");
                    } else {
                        cupon = pedirCupon();
                        descuento = calcularDescuento(subtotal, cupon);
                        iva = calcularIVA(subtotal, descuento);
                        totalPagar = calcularTotal(subtotal, descuento, iva);
                        opcionPago = pedirFormaPago();

                        // LLamado a Guardado de cliente
                        boolean guardado = guardarCliente(nombreCliente, fechaCita, totalPagar);
                        if (!guardado) {
                            System.out.println("No hay espacio para más clientes");
                        } else {

                            // Guardar copia del ticket para el reporte
                            ticketSubtotal = subtotal;
                            ticketCortes = cantidadCortes;
                            ticketShampoos = cantidadShampoos;
                            ticketTintes = cantidadTintes;
                            ticketPeinados = cantidadPeinados;

                            // Reiniciar acumuladores al terminar el pago
                            subtotal = 0;
                            cantidadCortes = 0;
                            cantidadShampoos = 0;
                            cantidadTintes = 0;
                            cantidadPeinados = 0;

                            pagado = true;
                            guardarEnArchivo(); 
                            System.out.println("Pago registrado");
                        }
                    }
                    break;

                case 4:
                    if (!clienteRegistrado) {
                        System.out.println("Primero debes registrar un cliente");
                    } else if (!pagado) {
                        System.out.println("Primero debes pagar antes de ver el reporte");
                    } else {
                        imprimirReporte(nombreCliente, fechaCita,
                                ticketCortes, ticketShampoos,
                                ticketTintes, ticketPeinados,
                                ticketSubtotal, descuento, iva, totalPagar, opcionPago);
                    }
                    break;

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

                case 6:
                    mostrarClientesOrdenados();
                    break;

                case 7:
                    guardarEnArchivo();
                    mostrarDespedida();
                    break;

                default:
                    System.out.println("Opción no válida, elige entre 1 y 7\n");
            }

        } while (opcion != 7);
    }
}
