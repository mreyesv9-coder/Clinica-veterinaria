// Clases concretas para diferentes tipos de atención
class Consulta implements Atencion {

    public String getTipoAtencion() {
        return "Consulta";
    }

    public double calcularCosto() {
        return 50.00;
    }
}
class Cirugia implements Atencion {

    public String getTipoAtencion() {
        return "Cirugía";
    }

    public double calcularCosto() {
        return 200.00;
  }
}
