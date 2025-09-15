// Clase Cita (Estado de la cita)
class Cita {
    private Cliente cliente;
    private Atencion atencion;
    private String estado; // Programada, Confirmada, Finalizada, Cancelada

    public Cita(Cliente cliente, Atencion atencion) {
        this.cliente = cliente;
        this.atencion = atencion;
        this.estado = "Programada";
    }

    public void confirmarCita() {
        this.estado = "Confirmada";
    }

    public void finalizarCita() {
        this.estado = "Finalizada";
    }

    public void cancelarCita() {
        this.estado = "Cancelada";
    }

    public String getEstado() {
        return estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Atencion getAtencion() {
        return atencion;
  }
}
