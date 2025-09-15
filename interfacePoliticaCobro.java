// Interfaces para abstracciones
interface Atencion {
    String getTipoAtencion();
    double calcularCosto();
}

interface PoliticaCobro {
    double aplicarPolitica(double costoBase);
}

interface ReglaAgendamiento {
    boolean puedeAgendar(String tipoAtencion, double duracion, double tiempo);
}
