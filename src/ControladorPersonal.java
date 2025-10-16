import java.util.ArrayList;

public class ControladorPersonal {
    private ArrayList<PersonalMedico> personal = new ArrayList<>();


    public boolean agregarPersonal(PersonalMedico p) {
        for (PersonalMedico x : personal) {
            if (x.getIdEmpleado() == p.getIdEmpleado()) {
                return false; // no duplicar ID
            }
        }
        personal.add(p);
        return true;
    }

    public PersonalMedico buscarPorId(int id) {
        for (PersonalMedico p : personal) {
            if (p.getIdEmpleado() == id) return p;
        }
        return null;
    }

    // para listar a todo ell personal
    public ArrayList<PersonalMedico> listarTodo() {
        return personal;
    }

    // calculo de la nomina por cada departamento, separado
    public double calcularNominaPorDepartamento(PersonalMedico.Departamento dep) {
        double total = 0;
        for (PersonalMedico p : personal) {
            if (p.getDepartamento() == dep) {
                total += p.calcularSalario();
            }
        }
        return total;
    }

    // Calculo de nómina total
    public double calcularNominaTotal() {
        double total = 0;
        for (PersonalMedico p : personal) {
            total += p.calcularSalario();
        }
        return total;
    }

    public ArrayList<PersonalMedico> listarPorDepartamento(PersonalMedico.Departamento dep) {
        ArrayList<PersonalMedico> lista = new ArrayList<>();
        for (PersonalMedico p : personal) {
            if (p.getDepartamento() == dep) lista.add(p);
        }
        return lista;
    }


    public void cargarPersonalPredeterminado() {
        DoctorGeneral doc = new DoctorGeneral(1, "Dra. Ana",
                PersonalMedico.Departamento.MEDICINA_GENERAL, 5, 8000,
                DoctorGeneral.EspecializacionGeneral.FAMILIAR, 20, 150);

        Cirujano cir = new Cirujano(2, "Dr. Luis",
                PersonalMedico.Departamento.CIRUGIA, 10, 12000, 600, 2000);
        cir.agregarTipoOperacion(Cirujano.TipoOperacion.GENERAL);

        Radiologo rad = new Radiologo(3, "Dra. López",
                PersonalMedico.Departamento.DIAGNOSTICO, 7, 9000, 300);
        rad.agregarEquipo(Radiologo.EquipoMedico.RX);

        Enfermero enf = new Enfermero(4, "Pedro",
                PersonalMedico.Departamento.ENFERMERIA, 4, 4000,
                Enfermero.Turno.NOCTURNO, 2, 500);

        personal.add(doc);
        personal.add(cir);
        personal.add(rad);
        personal.add(enf);

    }
}