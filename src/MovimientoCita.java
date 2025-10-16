public class MovimientoCita {
    private int idCita;
    private String fechaCambio;
    private CitaMedica.Estado estadoAnterior;
    private CitaMedica.Estado estadoNuevo;
    private String comentario;



    public MovimientoCita(int idCita, String fechaCambio, CitaMedica.Estado estadoAnterior,
                          CitaMedica.Estado estadoNuevo, String comentario) {
        this.idCita = idCita;
        this.fechaCambio = fechaCambio;
        this.estadoAnterior = estadoAnterior;
        this.estadoNuevo = estadoNuevo;
        this.comentario = comentario;
}

    public int getIdCita() {
        return idCita;
    }

    public String getFechaCambio() {
        return fechaCambio;
    }

    public CitaMedica.Estado getEstadoAnterior() {
        return estadoAnterior;
    }

    public CitaMedica.Estado getEstadoNuevo() {
        return estadoNuevo;
    }

    public String getComentario() {
        return comentario;
    }

    @Override
    public String toString() {
        return "[" + fechaCambio + "] Cita " + idCita + ": " +
                estadoAnterior + " -> " + estadoNuevo + " (" + comentario + ")";
    }
}



