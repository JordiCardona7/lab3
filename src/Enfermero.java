public class Enfermero extends PersonalMedico{

    enum Turno{
        DIURNO, NOCTURNO

    }

    private Turno turno;
    private int nivelCertificacion;
    private double bonoNocturno;

    public Enfermero(int idEmpleado, String nombre, Departamento departamento, int aniosExp, double salarioBase,
                     Turno turno, int nivelCertificacion, double bonoNocturno) {
        super(idEmpleado, nombre, departamento, aniosExp, salarioBase);
        this.turno = turno;
        this.nivelCertificacion = nivelCertificacion;
        this.bonoNocturno = bonoNocturno;
    }

    @Override
    public double calcularSalario() {
        // Si el turno es nocturno, suma el bono
        return salarioBase + (turno == Turno.NOCTURNO ? bonoNocturno : 0);
    }

    @Override
    public String toString() {
        return "Enfermero [" + nombre + "] - Turno: " + turno +
                " | Certificación: " + nivelCertificacion +
                " | Salario: $" + calcularSalario();
    }

}
