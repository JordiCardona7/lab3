import java.util.ArrayList;

public abstract class PersonalMedico {

    enum Departamento{
        URGENCIAS, CIRUGIA, DIAGNOSTICO, TERAPIA, ENFERMERIA, MEDICINA_GENERAL
    }

    protected int idEmpleado;
    protected String nombre;
    protected Departamento departamento;
    protected int aniosExp;
    protected double salarioBase;
    protected ArrayList<CitaMedica> citasAsignadas;


    public PersonalMedico(int idEmpleado, String nombre, Departamento departamento,
                          int aniosExp, double salarioBase) {
        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.departamento = departamento;
        this.aniosExp = aniosExp;
        this.salarioBase = salarioBase;
        this.citasAsignadas = new ArrayList<>();
    }


    public abstract double calcularSalario();

    public boolean estaDisponible(String fecha, String horaInicio, String horaFin, int idCitaIgnorar) {
        for (CitaMedica c : citasAsignadas) {
            // Si hay una cita con ese ID, se ignora \
            if (c.getIdCita() == idCitaIgnorar) continue;

            // Si ya existe una cita igual \
            if (c.getFecha().equals(fecha) &&
                    c.getHoraInicio().equals(horaInicio) &&
                    c.getHoraFin().equals(horaFin)) {
                return false;
            }
        }
        return true;
    }

    public void asignarCita(CitaMedica cita) {
        if (!estaDisponible(cita.getFecha(), cita.getHoraInicio(), cita.getHoraFin(), -1)) {
            throw new IllegalStateException("El médico " + nombre + " ya tiene una cita en ese horario.");
        }
        citasAsignadas.add(cita);
    }

    public void liberarPorCita(int idCita) {
        citasAsignadas.removeIf(c -> c.getIdCita() == idCita);
    }


    public int getIdEmpleado() {
        return idEmpleado;
    }
    public String getNombre() {
        return nombre;
    }
    public Departamento getDepartamento() {
        return departamento;
    }
    public int getAniosExp() {
        return aniosExp;
    }
    public double getSalarioBase() {
        return salarioBase;
    }
    public ArrayList<CitaMedica> getCitasAsignadas() {
        return citasAsignadas;
    }

    @Override
    public String toString() {
        return "Empleado[" + idEmpleado + "] " + nombre +
                " (" + departamento + ") Exp: " + aniosExp +
                " años - Base: " + salarioBase;
    }




}
