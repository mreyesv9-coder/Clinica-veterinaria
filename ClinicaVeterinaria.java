import java.util.ArrayList;
import java.util.List;

public class ClinicaVeterinaria {
    public static void main(String[] args) {
        System.out.println("Módulo de Agendamiento y Atención");

        //Registrar clientes y agendar citas
        Cliente cliente1 = new Cliente("panchito", "Perro");
        Cliente cliente2 = new Cliente("Milo", "Gato");

        Atencion atencion1 = new Consulta();
        Atencion atencion2 = new Cirugia();

        // Agendando citas
        Cita cita1 = new Cita(cliente1, atencion1);
        Cita cita2 = new Cita(cliente2, atencion2);

        //Aplicar reglas de agendamiento
        Agenda agenda = new Agenda();
        if (agenda.puedeAgendar(atencion1.getTipoAtencion(), 30, 9.0)) {
            System.out.println("Cita de" + cliente1.getNombre() + "agendada.");
        }

        System.out.println();
        //Evaluar el estado y emitir recibo
        List<Cita> citasProgramadas = new ArrayList<>();
        citasProgramadas.add(cita1);
        citasProgramadas.add(cita2);

        System.out.println("Resumen de Atenciones");
        for (Cita cita : citasProgramadas) {
            // Ejemplo de cambio de estado
            cita.finalizarCita();

            // Polimorfismo
            PoliticaCobro politica = new PoliticaDescuento();
            double costoFinal = politica.aplicarPolitica(cita.getAtencion().calcularCosto());

            System.out.println("Recibo para: " + cita.getCliente().getNombre());
            System.out.println("Tipo de Servicio: " + cita.getAtencion().getTipoAtencion());
            System.out.println("Costo Final: Q" + costoFinal);
            System.out.println("Estado de la cita: " + cita.getEstado());
            System.out.println("");
        }

        // Método de IA
        IA ia = new IA();
        ia.metodoEspecial();
 }
}