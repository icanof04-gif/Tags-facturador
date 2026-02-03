public class Facturador {

    // Enum para tipos de concierto
    public enum TipoConcierto {
        HEAVY("heavy", 4000d, 500, 20d, 5),
        ROCK("rock", 3000d, 1000, 30d, 0);
        
        private final String codigo;
        private final double precioBase;
        private final int umbralAsistentes;
        private final double precioExtraPorAsistente;
        private final int divisorCreditos;
        
        TipoConcierto(String codigo, double precioBase, int umbralAsistentes, 
                     double precioExtraPorAsistente, int divisorCreditos) {
            this.codigo = codigo;
            this.precioBase = precioBase;
            this.umbralAsistentes = umbralAsistentes;
            this.precioExtraPorAsistente = precioExtraPorAsistente;
            this.divisorCreditos = divisorCreditos;
        }
        
        public String getCodigo() { return codigo; }
        public double getPrecioBase() { return precioBase; }
        public int getUmbralAsistentes() { return umbralAsistentes; }
        public double getPrecioExtraPorAsistente() { return precioExtraPorAsistente; }
        public int getDivisorCreditos() { return divisorCreditos; }
        
        public static TipoConcierto fromCodigo(String codigo) {
            for (TipoConcierto tipo : values()) {
                if (tipo.codigo.equals(codigo)) {
                    return tipo;
                }
            }
            throw new IllegalArgumentException("Tipo de concierto desconocido: " + codigo);
        }
    }
    
    // Constantes para cálculo de créditos
    private static final int UMBRAL_CREDITOS = 500;
    
    // Constantes para IVA
    private static final double PORCENTAJE_IVA = 0.21;
    private static final double MULTIPLICADOR_CON_IVA = 1.21;

    // Datos del sistema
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

    public static void procesarFacturacion() {
        Double totalFactura = 0d;
        Integer creditosObtenidos = 0;

        System.out.println("FACTURA DE ACTUACIONES");
        System.out.println("Cliente: " + nombreCliente);

        for (int indiceActuacion = 0; indiceActuacion < actuacionesRealizadas.length; indiceActuacion++) {
            Integer indiceConcierto = actuacionesRealizadas[indiceActuacion][0];
            int asistentes = actuacionesRealizadas[indiceActuacion][1];
            String tipoConciertoCodigo = catalogoConciertos[indiceConcierto][1];
            TipoConcierto tipoConcierto = TipoConcierto.fromCodigo(tipoConciertoCodigo);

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

    private static Double calcularImporteActuacion(TipoConcierto tipoConcierto, int numeroAsistentes) {
        Double importeActuacion = tipoConcierto.getPrecioBase();
        
        if (numeroAsistentes > tipoConcierto.getUmbralAsistentes()) {
            importeActuacion += tipoConcierto.getPrecioExtraPorAsistente() * 
                              (numeroAsistentes - tipoConcierto.getUmbralAsistentes());
        }
        
        return importeActuacion;
    }

    private static Integer calcularCreditos(TipoConcierto tipoConcierto, int numeroAsistentes) {
        Integer creditos = Math.max(numeroAsistentes - UMBRAL_CREDITOS, 0);
        
        if (tipoConcierto.getDivisorCreditos() > 0) {
            creditos += numeroAsistentes / tipoConcierto.getDivisorCreditos();
        }
            
        return creditos;
    }
}