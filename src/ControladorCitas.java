import java.util.ArrayList;

public class ControladorCitas {
    private ControladorPersonal ctrlPersonal;          // para bscar personal disponible
    private ArrayList<CitaMedica> citas = new ArrayList<>();
    private ArrayList<MovimientoCita> historial = new ArrayList<>();
    private int generadorId = 1;



    public ControladorCitas(ControladorPersonal ctrlPersonal) {
        this.ctrlPersonal = ctrlPersonal;
    }
    public CitaMedica programarCita(Paciente p, CitaMedica.Tipo tipo,
                                    String fecha, String horaInicio, String horaFin) {
        PersonalMedico medico = asignarInteligente(tipo, fecha, horaInicio, horaFin, null);
        if (medico == null) return null;

        int id = generadorId++;
        CitaMedica c = new CitaMedica(id, p, medico, fecha, horaInicio, horaFin, tipo);
        medico.asignarCita(c);
        citas.add(c);

        historial.add(new MovimientoCita(id, "CREACION",
                CitaMedica.Estado.PROGRAMADA, CitaMedica.Estado.PROGRAMADA,
                "Creación de cita"));
        return c;
    }

    public boolean confirmarCita(int id) {
        CitaMedica c = buscarPorId(id);
        if (c == null) return false;
        CitaMedica.Estado antes = c.getEstado();
        c.confirmar();
        historial.add(new MovimientoCita(id, "CONFIRMAR", antes, c.getEstado(), "Confirmación"));
        return true;
    }

    public boolean completarCita(int id) {
        CitaMedica c = buscarPorId(id);
        if (c == null) return false;
        CitaMedica.Estado antes = c.getEstado();
        c.completar();
        historial.add(new MovimientoCita(id, "COMPLETAR", antes, c.getEstado(), "Completar"));
        return true;
    }

    public boolean cancelarCita(int id, String motivo) {
        CitaMedica c = buscarPorId(id);
        if (c == null) return false;
        PersonalMedico lib = c.getMedicoAsignado();
        CitaMedica.Estado antes = c.getEstado();

        // liberar agenda del medico y cancelar
        lib.liberarPorCita(id);
        c.cancelar();

        historial.add(new MovimientoCita(id, "CANCELAR", antes, c.getEstado(), "Motivo: " + motivo));
        return true;
    }

    // Reagendar intenta mismo medico, sino, busca otro
    public boolean reagendarAutomatico(int idCita, String nuevaFecha, String nuevaHoraInicio, String nuevaHoraFin) {
        CitaMedica c = buscarPorId(idCita);
        if (c == null) return false;

        PersonalMedico actual = c.getMedicoAsignado();
        CitaMedica.Estado antes = c.getEstado();

        //  mismo medico
        if (actual.estaDisponible(nuevaFecha, nuevaHoraInicio, nuevaHoraFin, idCita)) {
            c.reagendar(nuevaFecha, nuevaHoraInicio, nuevaHoraFin);
            historial.add(new MovimientoCita(idCita, "REAGENDAR", antes, c.getEstado(), "Mismo médico"));
            return true;
        }

        //  sustituto compatible
        PersonalMedico sustituto = asignarInteligente(c.getTipo(), nuevaFecha, nuevaHoraInicio, nuevaHoraFin, actual);
        if (sustituto != null) {
            actual.liberarPorCita(idCita);
            c.setMedicoAsignado(sustituto);
            c.reagendar(nuevaFecha, nuevaHoraInicio, nuevaHoraFin);
            sustituto.asignarCita(c);
            historial.add(new MovimientoCita(idCita, "REAGENDAR", antes, c.getEstado(), "Sustituto: " + sustituto.getNombre()));
            return true;
        }

        return false; // no se pudo reagendar
    }

    // consultar
    public CitaMedica buscarPorId(int id) {
        for (CitaMedica c : citas) if (c.getIdCita() == id) return c;
        return null;
    }

    public ArrayList<CitaMedica> listarPorEstado(CitaMedica.Estado e) {
        ArrayList<CitaMedica> r = new ArrayList<>();
        for (CitaMedica c : citas) if (c.getEstado() == e) r.add(c);
        return r;
    }

    public ArrayList<CitaMedica> listarTodas() { return citas; }
    public ArrayList<MovimientoCita> historialDe(int id) {
        ArrayList<MovimientoCita> r = new ArrayList<>();
        for (MovimientoCita m : historial) if (m.getIdCita() == id) r.add(m);
        return r;
    }

    // asginar
    private PersonalMedico asignarInteligente(CitaMedica.Tipo tipo,
                                              String fecha, String horaInicio, String horaFin,
                                              PersonalMedico excluir) {
        for (PersonalMedico p : ctrlPersonal.listarTodo()) {
            if (p == excluir) continue;
            if (!p.estaDisponible(fecha, horaInicio, horaFin, -1)) continue;

            boolean compatible =
                    (tipo == CitaMedica.Tipo.CONSULTA_GENERAL && p instanceof DoctorGeneral) ||
                            (tipo == CitaMedica.Tipo.CIRUGIA && p instanceof Cirujano) ||
                            (tipo == CitaMedica.Tipo.DIAGNOSTICO && p instanceof Radiologo) ||
                            (tipo == CitaMedica.Tipo.TERAPIA && p instanceof Enfermero);

            if (compatible) return p;
        }
        return null;
    }



}


