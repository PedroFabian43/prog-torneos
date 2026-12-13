public class Inscripcion {
    public static final String JUSTIFICANTE = """
                                            INSCRIPCIÓN TORNEO E-SPORTS
                                            ==============================
                                            Participante/Equipo: %s
                                            Modalidad: %s (Máx: %d jug.)
                                            Integrantes: %d | Duración: %dh
                                            Estado: %s
                                            Importe: %.2f€
                                            """;

    public static final String MSG_RECHAZADO = "RECHAZADA (Plazas inválidad o superadas)";
    public static final String MSG_VALIDO = "VALIDA";
    
    public static final String MSG_TOTAL = "Total recaudado: %.2f€";

    public static final double PRECIO_DUO = 10.0;
    public static final double PRECIO_SQUAD = 18.0;
    public static final double PRECIO_TEAM = 22.0;
    public static final double PRECIO_SOLO = 8.0;

    public static final double DESCUENTO = 0.12;

    public static final int HORAS_DESCUENTO = 3;

    public static final int MAX_INT_DUO = 2;
    public static final int MAX_INT_SQUAD = 4;
    public static final int MAX_INT_TEAM = 5;
    public static final int MAX_INT_SOLO = 1;

    private static double importeGrupal;

    private String nombre;
    private Modalidad modalidad;
    private int numIntegrantes;
    private int duracion;

    public Inscripcion(String nombre, Modalidad modalidad, int numIntegrantes, int duracion){
        this.nombre = nombre;
        this.modalidad = modalidad;
        this.numIntegrantes = numIntegrantes;
        this.duracion = duracion;
    }

    public boolean validar(){
        boolean estado = false;

        if(numIntegrantes > 0 && numIntegrantes <= comprobarIntegrantes()){
            estado = true;
        }

        return estado;
    }

    public int comprobarIntegrantes(){
        int maxIntegrantes = 0;
        switch (modalidad){
            case DUO_BATTLE_ROYALE -> maxIntegrantes = MAX_INT_DUO;
            case SQUAD_SHOOTER -> maxIntegrantes = MAX_INT_SQUAD;
            case TEAM_MOBA_5V5 -> maxIntegrantes = MAX_INT_TEAM;
            default -> maxIntegrantes = MAX_INT_SOLO;
        }

        return maxIntegrantes;
    }

    public double calcularImporte(){
        double importe = 0.0;

        if(validar()){
            importe = getPrecio() * duracion;
            if (duracion >= HORAS_DESCUENTO) {
                importe -= (importe * DESCUENTO);
            }
            importeGrupal += importe;
        }
        else{
            importe = 0;
        }

        return importe;
    }

    public double getPrecio(){
        double precio = 0.0;
        
        switch (modalidad){
            case DUO_BATTLE_ROYALE -> precio = PRECIO_DUO;
            case SQUAD_SHOOTER -> precio = PRECIO_SQUAD;
            case TEAM_MOBA_5V5 -> precio = PRECIO_TEAM;
            default -> precio = PRECIO_SOLO;
        }

        return precio;
    }

    public String toString(){
        String msgEstado = validar()?MSG_VALIDO:MSG_RECHAZADO;

        return String.format(JUSTIFICANTE, nombre, modalidad, comprobarIntegrantes(), numIntegrantes, duracion, msgEstado, calcularImporte());
    }

    public static String mostrarGastoGrupal(){
        
        return String.format(MSG_TOTAL, importeGrupal);
    }
}
