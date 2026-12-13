public class App {
    public static void main(String[] args) throws Exception {

        Inscripcion ins;
        Inscripcion ins2;
        Inscripcion ins3;
        Inscripcion ins4;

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
