public class CitaMedica {


    enum Tipo {
        CONSULTA_GENERAL, CIRUGIA, TERAPIA, DIAGNOSTICO

    }

    enum Estado{
        PROGRAMADA, CONFIRMADA, EN_PROGRESO, COMPLETADA, CANCELADA, REAGENDADA

    }

    private int idCita;
    private Paciente paciente;
    private PersonalMedico medicoAsignado;
    private String fecha;
    private String horaInicio;
    private String horaFin;
    private Tipo tipo;
    private Estado estado;


    public CitaMedica(int idCita, Paciente paciente, PersonalMedico medicoAsignado,
                      String fecha, String horaInicio, String horaFin, Tipo tipo) {
        this.idCita = idCita;
        this.paciente = paciente;
        this.medicoAsignado = medicoAsignado;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.tipo = tipo;
        this.estado = Estado.PROGRAMADA;
    }

    public void confirmar() {
        this.estado = Estado.CONFIRMADA;
    }

    public void marcarEnProgreso() {
        this.estado = Estado.EN_PROGRESO;
    }

    public void completar() {
        this.estado = Estado.COMPLETADA;
    }

    public void cancelar() {
        this.estado = Estado.CANCELADA;
    }

    public void reagendar(String nuevaFecha, String nuevaHoraInicio, String nuevaHoraFin) {
        this.fecha = nuevaFecha;
        this.horaInicio = nuevaHoraInicio;
        this.horaFin = nuevaHoraFin;
        this.estado = Estado.REAGENDADA;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public int getIdCita() {
        return idCita;
    }

    public CitaMedica.Estado getEstado() {
        return estado;
    }
    public CitaMedica.Tipo getTipo() {
        return tipo;
    }
    public PersonalMedico getMedicoAsignado() {
        return medicoAsignado;
    }
    public void setMedicoAsignado(PersonalMedico medicoAsignado) {
        this.medicoAsignado = medicoAsignado;
    }

    public String toString() {
        return "Cita[" + idCita + "] " + tipo +
                " | Paciente: " + paciente.getNombre() +
                " | Médico: " + medicoAsignado.getNombre() +
                " | Fecha: " + fecha + " " + horaInicio + "-" + horaFin +
                " | Estado: " + estado;
    }
}
