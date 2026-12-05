package data_structures;

import models.ResultadoOrdenamiento;

import java.util.Random;

/**
 * Institución: Universidad Tecnológica de Torreón.
 * Carrera: Ingeniería en Desarrollo de Software.
 * Alumno: [Juan Diego Arroyo Bucio.]
 * Materia: Estructura de Datos.
 */
public class OrdenamientoService {

    public static final int TAMANO_ARREGLO = 10_000;
    public static final int VALOR_MIN = -100_000;
    public static final int VALOR_MAX = 100_000;

    private int[] arregloBase;
    private int[] arregloSelection;
    private int[] arregloInsertion;
    private int[] arregloQuick;
    private boolean arreglosGenerados;

    public OrdenamientoService() {
        this.arreglosGenerados = false;
    }

    public boolean estanArreglosGenerados() {
        return arreglosGenerados;
    }

    public void generarArreglosAleatorios() {
        Random random = new Random();
        int[] nuevoBase = new int[TAMANO_ARREGLO];

        // Rango inclusivo de -100,000 a 100,000
        int rango = VALOR_MAX - VALOR_MIN + 1;
        for (int i = 0; i < TAMANO_ARREGLO; i++) {
            nuevoBase[i] = random.nextInt(rango) + VALOR_MIN;
        }

        this.arregloBase = nuevoBase;
        this.arregloSelection = copiarArreglo(nuevoBase);
        this.arregloInsertion = copiarArreglo(nuevoBase);
        this.arregloQuick = copiarArreglo(nuevoBase);
        this.arreglosGenerados = true;
    }

    private int[] copiarArreglo(int[] origen) {
        if (origen == null) {
            throw new IllegalStateException("El arreglo base no ha sido inicializado.");
        }
        int[] copia = new int[origen.length];
        System.arraycopy(origen, 0, copia, 0, origen.length);
        return copia;
    }

    public ResultadoOrdenamiento ejecutarSelectionSort() {
        validarDatosListos();
        int[] arr = copiarArreglo(this.arregloSelection);
        long pasos = 0;

        long inicioNs = System.nanoTime();
        for (int i = 0; i < arr.length - 1; i++) {
            int indiceMinimo = i;
            for (int j = i + 1; j < arr.length; j++) {
                pasos++;
                if (arr[j] < arr[indiceMinimo]) {
                    indiceMinimo = j;
                }
            }
            if (indiceMinimo != i) {
                int temp = arr[i];
                arr[i] = arr[indiceMinimo];
                arr[indiceMinimo] = temp;
            }
        }
        long finNs = System.nanoTime();

        this.arregloSelection = arr;
        double tiempoMs = (finNs - inicioNs) / 1_000_000.0;
        return new ResultadoOrdenamiento("Selection Sort", tiempoMs, pasos);
    }

    public ResultadoOrdenamiento ejecutarInsertionSort() {
        validarDatosListos();
        int[] arr = copiarArreglo(this.arregloInsertion);
        long pasos = 0;

        long inicioNs = System.nanoTime();
        for (int i = 1; i < arr.length; i++) {
            int clave = arr[i];
            int j = i - 1;

            while (j >= 0) {
                pasos++;
                if (arr[j] > clave) {
                    arr[j + 1] = arr[j];
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = clave;
        }
        long finNs = System.nanoTime();

        this.arregloInsertion = arr;
        double tiempoMs = (finNs - inicioNs) / 1_000_000.0;
        return new ResultadoOrdenamiento("Insertion Sort", tiempoMs, pasos);
    }

    public ResultadoOrdenamiento ejecutarQuickSort() {
        validarDatosListos();
        int[] arr = copiarArreglo(this.arregloQuick);
        long[] contadorPasos = new long[]{0};

        long inicioNs = System.nanoTime();
        if (arr.length > 0) {
            quickSortRecursivo(arr, 0, arr.length - 1, contadorPasos);
        }
        long finNs = System.nanoTime();

        this.arregloQuick = arr;
        double tiempoMs = (finNs - inicioNs) / 1_000_000.0;
        return new ResultadoOrdenamiento("Quick Sort", tiempoMs, contadorPasos[0]);
    }

    private void quickSortRecursivo(int[] arr, int bajo, int alto, long[] pasos) {
        if (bajo < alto) {
            pasos[0]++;
            int indicePivote = particionar(arr, bajo, alto, pasos);
            quickSortRecursivo(arr, bajo, indicePivote - 1, pasos);
            quickSortRecursivo(arr, indicePivote + 1, alto, pasos);
        }
    }

    private int particionar(int[] arr, int bajo, int alto, long[] pasos) {
        int pivote = arr[alto];
        int i = bajo - 1;

        for (int j = bajo; j < alto; j++) {
            pasos[0]++;
            if (arr[j] <= pivote) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[alto];
        arr[alto] = temp;

        return i + 1;
    }

    private void validarDatosListos() {
        if (!arreglosGenerados || arregloBase == null) {
            throw new IllegalStateException("Primero debes generar los arreglos aleatorios.");
        }
    }
}