package persistence.entity;

import java.time.LocalDate;

public class Mensaje {
    private int idMensaje;
    private int idAutor;
    private String mensaje;
    private LocalDate fechaMensaje;

    public int getIdMensaje() {
        return idMensaje;
    }

    public int getIdAutor() {
        return idAutor;
    }

    public LocalDate getFechaMensaje() {
        return fechaMensaje;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public void setIdMensaje(int idMensaje) {
        this.idMensaje = idMensaje;
    }

    public void setIdAutor(int idAutor) {
        this.idAutor = idAutor;
    }

    public void setFechaMensaje(LocalDate fechaMensaje) {
        this.fechaMensaje = fechaMensaje;
    }
}
