public class Facturador {

    // Constantes para precios base
    private static final double PRECIO_BASE_HEAVY = 4000d;
    private static final double PRECIO_BASE_ROCK = 3000d;
    
    // Constantes para umbrales de asistentes
    private static final int UMBRAL_ASISTENTES_HEAVY = 500;
    private static final int UMBRAL_ASISTENTES_ROCK = 1000;
    
    // Constantes para precios adicionales por asistente
    private static final double PRECIO_EXTRA_POR_ASISTENTE_HEAVY = 20d;
    private static final double PRECIO_EXTRA_POR_ASISTENTE_ROCK = 30d;
    
    // Constantes para cálculo de créditos
    private static final int UMBRAL_CREDITOS = 500;
    private static final int DIVISOR_CREDITOS_HEAVY = 5;
    
    // Constantes para IVA
    private static final double PORCENTAJE_IVA = 0.21;
    private static final double MULTIPLICADOR_CON_IVA = 1.21;

    // Datos del sistema con nombres más descriptivos
    static String[][] catalogoConciertos = {
        {"Tributo Robe", "heavy"},
        {"Homaneje Queen", "rock"},
        {"Magia Knoppler", "rock"},
        {"Demonios Rojos", "heavy"}
    };

    static Integer[][] actuacionesRealizadas = {{0, 2000}, {2, 1200}, {0, 950}, {3, 1140}};
    static String nombreCliente = "Ayuntamiento de Badajoz";

    // Constructor
    public Facturador() {
        // Constructor vacío
    }

    public static void main(String[] args) {
        try {
            new Facturador();
            procesarFacturacion();
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public static void procesarFacturacion() throws Exception {
        Double totalFactura = 0d;
        Integer creditosObtenidos = 0;

        System.out.println("FACTURA DE ACTUACIONES");
        System.out.println("Cliente: " + nombreCliente);

        for (int indiceActuacion = 0; indiceActuacion < actuacionesRealizadas.length; indiceActuacion++) {
            Integer indiceConcierto = actuacionesRealizadas[indiceActuacion][0];
            int asistentes = actuacionesRealizadas[indiceActuacion][1];
            String tipoConcierto = catalogoConciertos[indiceConcierto][1];

            Double importeActuacion = calcularImporteActuacion(tipoConcierto, asistentes);
            totalFactura += importeActuacion;

            creditosObtenidos += calcularCreditos(tipoConcierto, asistentes);

            System.out.println("\tConcierto: " + catalogoConciertos[indiceConcierto][0]);
            System.out.println("\t\tAsistentes: " + asistentes);
        }
        System.out.println("BASE IMPONIBLE: " + totalFactura + " euros");
        System.out.printf("IVA (21%%): %.2f euros\n", totalFactura * PORCENTAJE_IVA);
        System.out.printf("TOTAL FACTURA: %.2f euros\n", totalFactura * MULTIPLICADOR_CON_IVA);
        System.out.println("Créditos obtenidos: " + creditosObtenidos);
    }

    private static Double calcularImporteActuacion(String tipoConcierto, int numeroAsistentes) throws Exception {
        Double importeActuacion = 0d;

        switch (tipoConcierto) {
            case "heavy":
                importeActuacion = PRECIO_BASE_HEAVY;
                if (numeroAsistentes > UMBRAL_ASISTENTES_HEAVY)
                    importeActuacion += PRECIO_EXTRA_POR_ASISTENTE_HEAVY * (numeroAsistentes - UMBRAL_ASISTENTES_HEAVY);
                break;
            case "rock":
                importeActuacion = PRECIO_BASE_ROCK;
                if (numeroAsistentes > UMBRAL_ASISTENTES_ROCK)
                    importeActuacion += PRECIO_EXTRA_POR_ASISTENTE_ROCK * (numeroAsistentes - UMBRAL_ASISTENTES_ROCK);
                break;
            default:
                throw new Exception("Tipo de concierto desconocido.");
        }
        return importeActuacion;
    }

    private static Integer calcularCreditos(String tipoConcierto, int numeroAsistentes) {
        Integer creditos = 0;
        creditos += Math.max(numeroAsistentes - UMBRAL_CREDITOS, 0);
        if (tipoConcierto.equals("heavy"))
            creditos += numeroAsistentes / DIVISOR_CREDITOS_HEAVY;
        return creditos;
    }
}