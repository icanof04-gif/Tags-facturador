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

    // Datos del sistema
    static String[][] repertorio = {
        {"Tributo Robe", "heavy"},
        {"Homaneje Queen", "rock"},
        {"Magia Knoppler", "rock"},
        {"Demonios Rojos", "heavy"}
    };

    static Integer[][] actuaciones = {{0, 2000}, {2, 1200}, {0, 950}, {3, 1140}};
    static String cliente = "Ayuntamiento de Badajoz";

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
        Integer creditos = 0;

        System.out.println("FACTURA DE ACTUACIONES");
        System.out.println("Cliente: " + cliente);

        for (int i = 0; i < actuaciones.length; i++) {
            Integer iConcierto = actuaciones[i][0];
            int asistentes = actuaciones[i][1];
            String tipoConcierto = repertorio[iConcierto][1];

            Double importeActuacion = calcularImporteActuacion(tipoConcierto, asistentes);
            totalFactura += importeActuacion;

            creditos += calcularCreditos(tipoConcierto, asistentes);

            System.out.println("\tConcierto: " + repertorio[iConcierto][0]);
            System.out.println("\t\tAsistentes: " + asistentes);
        }
        System.out.println("BASE IMPONIBLE: " + totalFactura + " euros");
        System.out.printf("IVA (21%%): %.2f euros\n", totalFactura * PORCENTAJE_IVA);
        System.out.printf("TOTAL FACTURA: %.2f euros\n", totalFactura * MULTIPLICADOR_CON_IVA);
        System.out.println("Créditos obtenidos: " + creditos);
    }

    private static Double calcularImporteActuacion(String tipo, int asistentes) throws Exception {
        Double importeActuacion = 0d;

        switch (tipo) {
            case "heavy":
                importeActuacion = PRECIO_BASE_HEAVY;
                if (asistentes > UMBRAL_ASISTENTES_HEAVY)
                    importeActuacion += PRECIO_EXTRA_POR_ASISTENTE_HEAVY * (asistentes - UMBRAL_ASISTENTES_HEAVY);
                break;
            case "rock":
                importeActuacion = PRECIO_BASE_ROCK;
                if (asistentes > UMBRAL_ASISTENTES_ROCK)
                    importeActuacion += PRECIO_EXTRA_POR_ASISTENTE_ROCK * (asistentes - UMBRAL_ASISTENTES_ROCK);
                break;
            default:
                throw new Exception("Tipo de concierto desconocido.");
        }
        return importeActuacion;
    }

    private static Integer calcularCreditos(String tipo, int asistentes) {
        Integer creditos = 0;
        creditos += Math.max(asistentes - UMBRAL_CREDITOS, 0);
        if (tipo.equals("heavy"))
            creditos += asistentes / DIVISOR_CREDITOS_HEAVY;
        return creditos;
    }
}