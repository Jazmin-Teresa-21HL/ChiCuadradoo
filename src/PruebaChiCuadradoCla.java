import java.util.Arrays;

public class PruebaChiCuadradoCla {

    private static final double ALFA = 0.05;

    public static void main(String[] args) {
        String datosCrudos =
                "Adultos mayores\tComedia\nAdultos mayores\tComedia\nAdultos\tTerror\nAdultos\tDrama\nAdultos\tTerror\n" +
                        "Jóvenes\tComedia\nAdultos mayores\tTerror\nAdultos mayores\tDrama\nJóvenes\tDrama\nAdultos mayores\tDrama\n" +
                        "Adultos mayores\tDrama\nAdultos\tDrama\nAdultos mayores\tComedia\nAdultos mayores\tTerror\nAdultos mayores\tTerror\n" +
                        "Adultos\tDrama\nAdultos\tTerror\nAdultos\tDrama\nAdultos mayores\tComedia\nAdultos\tComedia\n" +
                        "Adultos mayores\tTerror\nJóvenes\tComedia\nAdultos mayores\tComedia\nAdultos\tComedia\nAdultos mayores\tDrama\n" +
                        "Adultos\tComedia\nJóvenes\tComedia\nJóvenes\tComedia\nJóvenes\tTerror\nAdultos\tTerror\n" +
                        "Adultos mayores\tTerror\nJóvenes\tDrama\nAdultos\tDrama\nJóvenes\tComedia\nJóvenes\tDrama\n" +
                        "Adultos mayores\tComedia\nJóvenes\tTerror\nAdultos mayores\tDrama\nAdultos\tDrama\nAdultos mayores\tDrama\n" +
                        "Adultos\tComedia\nAdultos mayores\tDrama\nAdultos\tDrama\nJóvenes\tTerror\nAdultos\tDrama\n" +
                        "Jóvenes\tDrama\nJóvenes\tDrama\nAdultos mayores\tTerror\nAdultos\tTerror\nJóvenes\tComedia\n" +
                        "Adultos\tComedia\nAdultos\tTerror\nAdultos mayores\tDrama\nJóvenes\tDrama\nJóvenes\tComedia\n" +
                        "Adultos\tComedia\nAdultos mayores\tDrama\nJóvenes\tComedia\nAdultos mayores\tTerror\nJóvenes\tComedia\n" +
                        "Adultos\tTerror\nJóvenes\tDrama\nAdultos mayores\tDrama\nAdultos mayores\tTerror\nAdultos\tDrama\n" +
                        "Adultos mayores\tComedia\nAdultos mayores\tDrama\nAdultos\tComedia\nAdultos\tDrama\nJóvenes\tComedia\n" +
                        "Adultos\tDrama\nAdultos mayores\tDrama\nAdultos mayores\tComedia\nAdultos\tTerror\nAdultos mayores\tDrama\n" +
                        "Jóvenes\tComedia\nJóvenes\tTerror\nJóvenes\tDrama\nJóvenes\tDrama\nAdultos\tComedia\n" +
                        "Jóvenes\tComedia\nAdultos\tComedia\nJóvenes\tTerror\nAdultos mayores\tComedia\nAdultos\tDrama\n" +
                        "Adultos\tDrama\nJóvenes\tDrama\nAdultos\tDrama\nAdultos\tTerror\nAdultos\tComedia\n" +
                        "Jóvenes\tDrama\nAdultos mayores\tComedia\nAdultos mayores\tTerror\nJóvenes\tTerror\nJóvenes\tComedia\n" +
                        "Adultos\tTerror\nJóvenes\tTerror\nJóvenes\tTerror\nJóvenes\tComedia\nAdultos mayores\tDrama\n" +
                        "Adultos\tDrama\nAdultos mayores\tDrama\nAdultos\tTerror\nAdultos mayores\tComedia\nJóvenes\tDrama\n" +
                        "Adultos\tTerror\nAdultos\tDrama\nAdultos mayores\tDrama\nAdultos mayores\tTerror\nAdultos\tTerror\n" +
                        "Jóvenes\tDrama\nAdultos mayores\tTerror\nAdultos\tDrama\nJóvenes\tDrama\nAdultos mayores\tComedia\n" +
                        "Adultos mayores\tComedia\nAdultos\tTerror\nAdultos mayores\tTerror\nAdultos\tDrama\nAdultos mayores\tDrama\n" +
                        "Adultos\tTerror\nAdultos mayores\tComedia\nAdultos\tTerror\nAdultos mayores\tComedia\nAdultos mayores\tTerror\n" +
                        "Jóvenes\tComedia\nAdultos mayores\tTerror\nAdultos mayores\tTerror\nAdultos mayores\tComedia\nAdultos\tComedia\n" +
                        "Jóvenes\tComedia\nAdultos mayores\tComedia\nAdultos mayores\tDrama\nAdultos\tDrama\nJóvenes\tTerror\n" +
                        "Jóvenes\tDrama\nJóvenes\tDrama\nAdultos mayores\tComedia\nAdultos\tDrama\nAdultos mayores\tTerror\n" +
                        "Jóvenes\tTerror\nAdultos\tComedia\nJóvenes\tTerror\nJóvenes\tTerror\nJóvenes\tComedia\n" +
                        "Adultos mayores\tComedia\nJóvenes\tTerror\nAdultos\tTerror\nAdultos mayores\tTerror\nJóvenes\tTerror\n" +
                        "Adultos\tTerror\nAdultos\tComedia\nAdultos\tComedia\nAdultos mayores\tComedia\nJóvenes\tComedia\n" +
                        "Jóvenes\tComedia\nJóvenes\tComedia\nAdultos mayores\tComedia\nAdultos mayores\tComedia\nAdultos\tDrama\n" +
                        "Adultos mayores\tDrama\nAdultos\tTerror\nAdultos mayores\tTerror\nAdultos\tComedia\nAdultos mayores\tComedia\n" +
                        "Adultos mayores\tDrama\nAdultos mayores\tComedia\nAdultos\tComedia\nAdultos mayores\tComedia\nAdultos mayores\tDrama\n" +
                        "Jóvenes\tComedia\nAdultos\tComedia\nAdultos\tTerror\nAdultos\tTerror\nAdultos\tDrama\n" +
                        "Adultos mayores\tDrama\nAdultos\tComedia\nJóvenes\tDrama\nAdultos mayores\tDrama\nJóvenes\tDrama\n" +
                        "Adultos mayores\tTerror\nJóvenes\tTerror\nAdultos mayores\tDrama\nJóvenes\tTerror\nAdultos mayores\tDrama\n" +
                        "Jóvenes\tDrama\nAdultos\tDrama\nJóvenes\tDrama\nAdultos mayores\tComedia\nAdultos\tComedia\n" +
                        "Adultos\tTerror\nAdultos\tComedia\nAdultos mayores\tDrama\nAdultos\tTerror\nJóvenes\tComedia\n" +
                        "Adultos\tComedia\nAdultos mayores\tComedia\nAdultos mayores\tComedia\nJóvenes\tComedia\nAdultos mayores\tDrama";

        String[] gruposEdad = {"Jóvenes", "Adultos", "Adultos mayores"};
        String[] generos = {"Comedia", "Terror", "Drama"};

        System.out.println("--- PRUEBA CHI-CUADRADO (INDEPENDENCIA) ---\n");

        int[][] tablaObservada = parsearDatos(datosCrudos, gruposEdad, generos);
        System.out.println("TABLA 1: FRECUENCIAS OBSERVADAS (O)");
        imprimirTablaConTotales(tablaObservada, gruposEdad,generos);

        double[][] tablaEsperada = calcularTablaEsperada(tablaObservada);
        System.out.println("\nTABLA 2: FRECUENCIAS ESPERADAS (E)");
        imprimirTablaConTotales(tablaEsperada, gruposEdad, generos);

        double[][] tablaContribuciones = calcularTablaContribuciones(tablaObservada, tablaEsperada);
        System.out.println("\nTABLA 3: CONTRIBUCIONES ((O-E)² / E)");
        imprimirTablaConTotales(tablaContribuciones, gruposEdad, generos);

        double chiCuadradoCalculado = calcularChiCuadradoTotal(tablaContribuciones);
        int gl = (gruposEdad.length - 1) * (generos.length - 1);
        double valorCritico = 9.488;

        System.out.println("\n--- TABLA FINAL DE RESULTADOS ---");
        System.out.printf("%-30s %.4f\n", "Chi-Cuadrado Calculado (χ²):", chiCuadradoCalculado);
        System.out.printf("%-30s %d\n", "Grados de Libertad:", gl);
        System.out.printf("%-30s %.3f\n", "Valor Crítico (α=0.05):", valorCritico);

        if (chiCuadradoCalculado > valorCritico) {
            System.out.println("\nConclusión: χ² calculado > valor crítico → Se RECHAZA H₀.");
            System.out.println("Hay evidencia de relación entre grupo de edad y género de película.");
        } else {
            System.out.println("\nConclusión: χ² calculado <= valor crítico → No se rechaza H₀.");
            System.out.println("No hay evidencia suficiente de relación entre las variables.");
        }
    }

    // === MÉTODOS DE CÁLCULO ===

    public static int[][] parsearDatos(String datos, String[] filas, String[] columnas) {
        int[][] tabla = new int[filas.length][columnas.length];
        for (String linea : datos.split("\n")) {
            String[] partes = linea.trim().split("\t");
            if (partes.length == 2) {
                int f = Arrays.asList(filas).indexOf(partes[0]);
                int c = Arrays.asList(columnas).indexOf(partes[1]);
                if (f != -1 && c != -1) tabla[f][c]++;
            }
        }
        return tabla;
    }
//
    public static double[][] calcularTablaEsperada(int[][] obs) {
        int[] totFila = calcularTotales(obs, true);
        int[] totCol = calcularTotales(obs, false);
        int total = Arrays.stream(totFila).sum();
        double[][] esperada = new double[obs.length][obs[0].length];
        for (int i = 0; i < obs.length; i++)
            for (int j = 0; j < obs[0].length; j++)
                esperada[i][j] = (double) totFila[i] * totCol[j] / total;
        return esperada;
    }

    public static double[][] calcularTablaContribuciones(int[][] obs, double[][] esp) {
        double[][] contrib = new double[obs.length][obs[0].length];
        for (int i = 0; i < obs.length; i++)
            for (int j = 0; j < obs[0].length; j++)
                contrib[i][j] = Math.pow(obs[i][j] - esp[i][j], 2) / esp[i][j];
        return contrib;
    }

    public static double calcularChiCuadradoTotal(double[][] contrib) {
        double total = 0;
        for (double[] fila : contrib)
            for (double v : fila)
                total += v;
        return total;
    }

    public static int[] calcularTotales(int[][] tabla, boolean porFila) {
        int f = tabla.length, c = tabla[0].length;
        int[] totales = porFila ? new int[f] : new int[c];
        for (int i = 0; i < f; i++)
            for (int j = 0; j < c; j++)
                if (porFila) totales[i] += tabla[i][j];
                else totales[j] += tabla[i][j];
        return totales;
    }

    // === IMPRESIÓN CON TOTALES ===

    public static void imprimirTablaConTotales(int[][] tabla, String[] filas, String[] cols) {
        double[][] d = new double[tabla.length][tabla[0].length];
        for (int i = 0; i < tabla.length; i++)
            for (int j = 0; j < tabla[i].length; j++)
                d[i][j] = tabla[i][j];
        imprimirTablaConTotales(d, filas, cols, "%-10.0f");
    }

    public static void imprimirTablaConTotales(double[][] tabla, String[] filas, String[] cols) {
        imprimirTablaConTotales(tabla, filas, cols, "%-10.2f");
    }

    public static void imprimirTablaConTotales(double[][] tabla, String[] filas, String[] cols, String formato) {
        int f = tabla.length, c = tabla[0].length;
        double[] totFila = new double[f];
        double[] totCol = new double[c];
        double totalGeneral = 0;

        for (int i = 0; i < f; i++)
            for (int j = 0; j < c; j++) {
                totFila[i] += tabla[i][j];
                totCol[j] += tabla[i][j];
                totalGeneral += tabla[i][j];
            }

        System.out.printf("%-15s", "Grupo \\ Género");
        for (String col : cols) System.out.printf("%-10s", col);
        System.out.printf("%-10s\n", "Total");
        System.out.println("----------------------------------------------------------");

        for (int i = 0; i < f; i++) {
            System.out.printf("%-15s", filas[i]);
            for (int j = 0; j < c; j++)
                System.out.printf(formato, tabla[i][j]);
            System.out.printf(formato, totFila[i]);
            System.out.println();
        }

        System.out.println("----------------------------------------------------------");
        System.out.printf("%-15s", "Total");
        for (double colTotal : totCol)
            System.out.printf(formato, colTotal);
        System.out.printf(formato, totalGeneral);
        System.out.println();
    }
}
