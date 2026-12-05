package ui;

import data_structures.OrdenamientoService;
import models.ResultadoOrdenamiento;
import utils.Validaciones;

import java.util.Scanner;

/**
 * Institución: Universidad Tecnológica de Torreón.
 * Carrera: Ingeniería en Desarrollo de Software.
 * Alumno: [Juan Diego Arroyo Bucio.]
 * Materia: Estructura de Datos.
 */
public class MenuController {

    private final Scanner scanner;
    private final OrdenamientoService service;

    public MenuController() {
        this.scanner = new Scanner(System.in);
        this.service = new OrdenamientoService();
    }

    public void iniciar() {
        int opcion = -1;

        while (opcion != 4) {
            mostrarMenu();
            opcion = Validaciones.leerEntero(scanner, "Selecciona una opcion: ");

            try {
                switch (opcion) {
                    case 1 -> manejarGenerarArreglos();
                    case 2 -> manejarOrdenar();
                    case 3 -> mostrarCreditos();
                    case 4 -> System.out.println("Saliendo del programa. ¡Exito, Bucio!");
                    default -> System.out.println("Opcion no valida. Elige entre 1 y 4.");
                }
            } catch (IllegalStateException e) {
                System.out.println("Aviso: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private void mostrarMenu() {
        System.out.println("=== COMPARACION DE ALGORITMOS DE ORDENAMIENTO ===");
        System.out.println("1. Generar Arreglos Aleatorios");
        System.out.println("2. Ordenar");
        System.out.println("3. Creditos");
        System.out.println("4. Salir");
    }

    private void manejarGenerarArreglos() {
        service.generarArreglosAleatorios();
        System.out.println("Se generaron los 3 arreglos de " + OrdenamientoService.TAMANO_ARREGLO
                + " elementos (" + OrdenamientoService.VALOR_MIN + " a " + OrdenamientoService.VALOR_MAX
                + ") con exactamente los mismos numeros aleatorios.");
    }

    private void manejarOrdenar() {
        if (!service.estanArreglosGenerados()) {
            System.out.println("Primero genera los arreglos aleatorios en la opcion 1.");
            return;
        }

        ResultadoOrdenamiento resSelection = service.ejecutarSelectionSort();
        ResultadoOrdenamiento resInsertion = service.ejecutarInsertionSort();
        ResultadoOrdenamiento resQuick = service.ejecutarQuickSort();

        System.out.println("--- Resultados de ordenamiento (sin mostrar arreglos) ---");
        imprimirResultado(resSelection);
        imprimirResultado(resInsertion);
        imprimirResultado(resQuick);
    }

    private void imprimirResultado(ResultadoOrdenamiento res) {
        System.out.printf("%-16s | Tiempo: %10.4f ms | Pasos: %,d%n",
                res.getNombreAlgoritmo(), res.getTiempoMs(), res.getPasos());
    }

    private void mostrarCreditos() {
        System.out.println("--- CREDITOS ---");
        System.out.println("Materia: Estructura de Datos");
        System.out.println("Alumno: Juan Diego Arroyo Bucio");
        System.out.println("Matricula: 55420050");
    }
}