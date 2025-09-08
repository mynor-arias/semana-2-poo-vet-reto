package org.example;

import java.time.LocalDateTime;

public class Cita {
    private long id;
    private String motivo;
    private estadoCita estado;
    private paciente paciente;
    private Dueno dueno;
    private LocalDateTime fechaHora;

    // Constructor
    public Cita(long id, String motivo, paciente paciente, Dueno dueno, LocalDateTime fechaHora) {
        this.id = id;
        this.motivo = motivo;
        this.paciente = paciente;
        this.dueno = dueno;
        this.fechaHora = fechaHora;
        this.estado = estadoCita.PROGRAMADA;
    }

    // Getters y setters
    public long getId() {return id;}
    public void setId(long id) {this.id = id;}
    public String getMotivo() {return motivo;}
    public void setMotivo(String motivo) {this.motivo = motivo;}
    public estadoCita getEstado() {return estado;}
    public void setEstado(estadoCita estado){this.estado = estado;}
    public paciente getPaciente() {return paciente;}
    public void setPaciente(paciente paciente) {this.paciente = paciente;}
    public Dueno getDueno() {return dueno;}
    public void setDueno(Dueno dueno) {this.dueno = dueno;}
    public LocalDateTime getFechaHora() {return fechaHora;}
    public void setFechaHora(LocalDateTime fechaHora) {this.fechaHora = fechaHora;}

    // Metodos
    public void reAgendar(LocalDateTime nuevaFecha){
        if (estado == estadoCita.PROGRAMADA) {
            setFechaHora(nuevaFecha);
        }
    }

    public void cancelar(String razon){
        setEstado(estadoCita.CANCELADA);
    }

    public void marcarAtendida(){
        setEstado(estadoCita.ATENDIDO);
    }

    // Metodo resumen
    public String resumen() {
        return "Cita ID: " + id + ", Paciente: " + paciente.getNombre() +
                ", Dueno: " + dueno.getNombreCompleto() + ", Fecha: " + fechaHora +
                ", Motivo: " + motivo;
    }
}

