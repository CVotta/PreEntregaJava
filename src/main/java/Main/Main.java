package Main;

import Servicios.TechLabService;
import java.util.Scanner;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    // Colores ANSI para la interfaz
    public static final String RESET = "\u001B[0m";
    public static final String CYAN = "\u001B[36m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String VERDE = "\u001B[32m";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TechLabService service = new TechLabService();
        int opcion = 0;

        do {
            LOGGER.info(CYAN + "\n╔══════════════════════════════════════════════════════════════╗" + RESET);
            LOGGER.info(CYAN + "║               SISTEMA DE GESTIÓN - TECHLAB                   ║" + RESET);
            LOGGER.info(CYAN + "╠══════════════════════════════════════════════════════════════╣" + RESET);
            LOGGER.info(CYAN + "║" + RESET + "  1) Agregar producto                                         " + CYAN + "║" + RESET);
            LOGGER.info(CYAN + "║" + RESET + "  2) Listar productos                                         " + CYAN + "║" + RESET);
            LOGGER.info(CYAN + "║" + RESET + "  3) Buscar/Actualizar producto                               " + CYAN + "║" + RESET);
            LOGGER.info(CYAN + "║" + RESET + "  4) Eliminar producto                                        " + CYAN + "║" + RESET);
            LOGGER.info(CYAN + "║" + RESET + "  5) Crear un pedido                                          " + CYAN + "║" + RESET);
            LOGGER.info(CYAN + "║" + RESET + "  6) Listar pedidos                                           " + CYAN + "║" + RESET);
            LOGGER.info(CYAN + "║" + RESET + "  7) Eliminar pedido                                          " + CYAN + "║" + RESET);
            LOGGER.info(CYAN + "║" + RESET + "  8) Salir                                                    " + CYAN + "║" + RESET);
            LOGGER.info(CYAN + "╚══════════════════════════════════════════════════════════════╝" + RESET);
            LOGGER.info(AMARILLO + "👉 Elija una opción: " + RESET);

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        service.agregarProducto(scanner);
                        break;
                    case 2:
                        service.listarProductos();
                        break;
                    case 3:
                        service.buscarOActualizarProducto(scanner);
                        break;
                    case 4:
                        service.eliminarProducto(scanner);
                        break;
                    case 5:
                        service.crearPedido(scanner);
                        break;
                    case 6:
                        service.listarPedidos();
                        break;
                    case 7:
                        service.eliminarPedido(scanner);
                        break;
                    case 8:
                        LOGGER.info(VERDE + "\n¡Gracias por utilizar TechLab! Saliendo del sistema..." + RESET);
                        break;
                    default:
                        LOGGER.warning(AMARILLO + "⚠️ Opción no válida. Por favor, elija entre 1 y 8." + RESET);
                }
            } catch (NumberFormatException e) {
                LOGGER.warning(AMARILLO + "⚠️ Error: Debe ingresar un número válido correspondiente al menú." + RESET);
            }

        } while (opcion != 8);

        scanner.close();
    }
}