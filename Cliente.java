// Clase Cliente (para representar al cliente/paciente)
class Cliente {
    private String nombre;
    private String especie;

    public Cliente(String nombre, String especie) {
        this.nombre = nombre;
        this.especie = especie;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public String toString() {
        return "Cliente: " + nombre + " (" + especie+")";
}
}
