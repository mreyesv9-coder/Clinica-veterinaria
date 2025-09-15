// Clase Agenda (Reglas de agendamiento)
class Agenda implements ReglaAgendamiento {

    public boolean puedeAgendar(String tipoAtencion, double duracion, double tiempo) {
        // Implementación simple de una regla
        if (duracion > 60) {
            System.out.println("Citas de más de 60 minutos requieren aprobación especial.");
            return false;
        }
        return true;
}
}
