public class Main {
    public static void main(String[] args) {
        // controladores
        ControladorPersonal ctrlPersonal = new ControladorPersonal();
        ctrlPersonal.cargarPersonalPredeterminado();

        ControladorCitas ctrlCitas = new ControladorCitas(ctrlPersonal);

        // vistas
        VistaPersonal vistaPersonal = new VistaPersonal(ctrlPersonal);
        VistaCitas vistaCitas = new VistaCitas(ctrlCitas);
        VistaPrincipal vistaPrincipal = new VistaPrincipal(vistaPersonal, vistaCitas);

        // iniciar sistema
        vistaPrincipal.iniciar();
    }
}
