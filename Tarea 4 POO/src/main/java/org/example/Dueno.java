package org.example;

public class Dueno {
    private long id;
    private String nombreCompleto;
    private String direccion;
    private String correo;
    private String telefono;
    private int DPI;
    private paciente paciente;

    // Constructor completo
    public Dueno(long id, String nombreCompleto, String telefono, String email, String direccion) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.correo = email;
        this.direccion = direccion;
    }

    // Constructor con valores por defecto
    public Dueno(long id, String nombreCompleto, String telefono) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.correo = null;
        this.direccion = "sin direccion";
    }

    // Constructor
    public Dueno() {

    }

    // Getters y setters
    public long getId() {return id;}
    public void setId(long id) {this.id = id;}
    public String getNombreCompleto() {return nombreCompleto;}
    public void setNombreCompleto(String nombreCompleto) {this.nombreCompleto = nombreCompleto;}
    public String getDireccion() {return direccion;}
    public void setDireccion(String direccion) {this.direccion = direccion;}
    public String getCorreo() {return correo;}
    public void setCorreo(String correo) {this.correo = correo;}
    public String getTelefono() {return telefono;}
    public void setTelefono(String telefono) {this.telefono = telefono;}
    public int getDPI() {return DPI;}
    public void setDPI(int IdPersonal) {this.DPI = IdPersonal;}
    public paciente getPaciente() {return paciente;}
    public void setPaciente(paciente paciente) {this.paciente = paciente;}

    // Metodos
    public void actualizarTelefono(String telefono){
        this.telefono = telefono;
    }

    public void actualizarEmail(String Email){
        setCorreo(Email);
    }

    // Metodo resumen
    public String resumen() {
        return "ID: " + id + ", Nombre: " + nombreCompleto + ", Telefono: " + telefono +
                ", Email: " + correo + ", Direccion: " + direccion;
    }
}