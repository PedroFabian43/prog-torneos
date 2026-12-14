import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        final String PETICION_NOMBRE = "Nombre: ";
        final String PETICION_INTEGRANTES = "Número integrantes: ";
        final String PETICION_DURACION = "Duración: ";
        Inscripcion ins;
        Inscripcion ins2;
        Inscripcion ins3;
        Inscripcion ins4;

        Scanner sc = new Scanner(System.in);

        ins = new Inscripcion("Juan", Modalidad.DUO_BATTLE_ROYALE, 2, 3);
        System.out.println(ins.toString());
        ins2 = new Inscripcion("Maria", Modalidad.SQUAD_SHOOTER, 3, 1);
        System.out.println(ins2.toString());
        ins3 = new Inscripcion("Valeria", Modalidad.TEAM_MOBA_5V5, 3, 2);
        System.out.println(ins3.toString());
        ins4 = new Inscripcion("Pedro", Modalidad.SOLO_FIGHTING, 2, 5);
        System.out.println(ins4.toString());

        System.out.println(Inscripcion.mostrarGastoGrupal());
    }
}
