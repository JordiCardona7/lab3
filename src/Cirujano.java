import java.util.ArrayList;

public class Cirujano extends PersonalMedico{

    enum TipoOperacion{

        CARDIACA, ORTOPEDICA, NEURO, GENERAL

    }

    private int horasCirujiaDisp;
    private double tarifaHoraCirujia;
    private int bonoPorRiesgo;

    private ArrayList<TipoOperacion> tiposOperaciones;
    private int horasCirugia;
    private double tarifaHoraCirugia;
    private double bonoRiesgo;

    public Cirujano(int idEmpleado, String nombre, Departamento departamento, int aniosExp, double salarioBase,
                    double tarifaHoraCirugia, double bonoRiesgo) {
        super(idEmpleado, nombre, departamento, aniosExp, salarioBase);
        this.tarifaHoraCirugia = tarifaHoraCirugia;
        this.bonoRiesgo = bonoRiesgo;
        this.horasCirugia = 0;
        this.tiposOperaciones = new ArrayList<>();
    }

    public void agregarTipoOperacion(TipoOperacion t) {
        for (TipoOperacion x : tiposOperaciones) {
            if (x == t) return;
        }
        tiposOperaciones.add(t);
    }

    // suma las horas de cirugía realizadas xd
    public void registrarHorasCirugia(int horas) {
        if (horas > 0) {
            this.horasCirugia += horas;
        }
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (horasCirugia * tarifaHoraCirugia) + bonoRiesgo;
    }


    @Override
    public String toString() {
        return "Cirujano [" + nombre + "] " +
                "| Operaciones: " + tiposOperaciones +
                " | Horas: " + horasCirugia +
                " | Salario: $" + calcularSalario();
    }

}
