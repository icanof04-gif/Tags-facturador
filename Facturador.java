import java.util.Arrays;
import java.util.List;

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
    
    // Clase para representar un concierto
    public static class Concierto {
        private final String nombre;
        private final TipoConcierto tipo;
        
        public Concierto(String nombre, TipoConcierto tipo) {
            this.nombre = nombre;
            this.tipo = tipo;
        }
        
        public String getNombre() { return nombre; }
        public TipoConcierto getTipo() { return tipo; }
    }
    
    // Clase para representar una actuación
    public static class Actuacion {
        private final Concierto concierto;
        private final int asistentes;
        
        public Actuacion(Concierto concierto, int asistentes) {
            this.concierto = concierto;
            this.asistentes = asistentes;
        }
        
        public Concierto getConcierto() { return concierto; }
        public int getAsistentes() { return asistentes; }
    }
    
    // Constantes para cálculo de créditos
    private static final int UMBRAL_CREDITOS = 500;
    
    // Constantes para IVA
    private static final double PORCENTAJE_IVA = 0.21;
    private static final double MULTIPLICADOR_CON_IVA = 1.21;
    
    // Datos del sistema
    static List<Concierto> catalogoConciertos = Arrays.asList(
        new Concierto("Tributo Robe", TipoConcierto.HEAVY),
        new Concierto("Homaneje Queen", TipoConcierto.ROCK),
        new Concierto("Magia Knoppler", TipoConcierto.ROCK),
        new Concierto("Demonios Rojos", TipoConcierto.HEAVY)
    );
    
    static List<Actuacion> actuacionesRealizadas = Arrays.asList(
        new Actuacion(catalogoConciertos.get(0), 2000),
        new Actuacion(catalogoConciertos.get(2), 1200),
        new Actuacion(catalogoConciertos.get(0), 950),
        new Actuacion(catalogoConciertos.get(3), 1140)
    );
    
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
        
        for (Actuacion actuacion : actuacionesRealizadas) {
            Double importeActuacion = calcularImporteActuacion(actuacion);
            totalFactura += importeActuacion;
            
            creditosObtenidos += calcularCreditos(actuacion);
            
            System.out.println("\tConcierto: " + actuacion.getConcierto().getNombre());
            System.out.println("\t\tAsistentes: " + actuacion.getAsistentes());
        }
        
        System.out.println("BASE IMPONIBLE: " + totalFactura + " euros");
        System.out.printf("IVA (21%%): %.2f euros\n", totalFactura * PORCENTAJE_IVA);
        System.out.printf("TOTAL FACTURA: %.2f euros\n", totalFactura * MULTIPLICADOR_CON_IVA);
        System.out.println("Créditos obtenidos: " + creditosObtenidos);
    }
    
    private static Double calcularImporteActuacion(Actuacion actuacion) {
        TipoConcierto tipoConcierto = actuacion.getConcierto().getTipo();
        int numeroAsistentes = actuacion.getAsistentes();
        
        Double importeActuacion = tipoConcierto.getPrecioBase();
        
        if (numeroAsistentes > tipoConcierto.getUmbralAsistentes()) {
            importeActuacion += tipoConcierto.getPrecioExtraPorAsistente() * 
                              (numeroAsistentes - tipoConcierto.getUmbralAsistentes());
        }
        
        return importeActuacion;
    }
    
    private static Integer calcularCreditos(Actuacion actuacion) {
        TipoConcierto tipoConcierto = actuacion.getConcierto().getTipo();
        int numeroAsistentes = actuacion.getAsistentes();
        
        Integer creditos = Math.max(numeroAsistentes - UMBRAL_CREDITOS, 0);
        
        if (tipoConcierto.getDivisorCreditos() > 0) {
            creditos += numeroAsistentes / tipoConcierto.getDivisorCreditos();
        }
            
        return creditos;
    }
}