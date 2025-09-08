package org.example;

public class paciente {
    private long id;
    private String nombre;
    private String especie;
    private String raza;
    private int edadMeses;
    private double pesoKg;

    // Constructor
    public paciente(long id, String nombre, String especie, String raza, int edadMeses, double pesoKg) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edadMeses = edadMeses;
        this.pesoKg = pesoKg;
    }

    // Constructor con valores por defecto
    public paciente(long id, String nombre, String especie) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = "mestizo";
        this.edadMeses = 1;
        this.pesoKg = 1.0;
    }

    // Constructor
    public paciente() {

    }

    // Getters y setters
    public long getId() {return id;}
    public void setId(long id) {this.id = id;}
    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}
    public String getEspecie() {return especie;}
    public void setEspecie(String especie) {this.especie = especie;}
    public String getRaza() {return raza;}
    public void setRaza(String raza) {this.raza = raza;}
    public int getEdadMeses() {return edadMeses;}
    public void setEdadMeses(int edadMeses) {this.edadMeses = edadMeses;}
    public double getPesoKg() {return pesoKg;}
    public void setPesokg(double pesoKg){this.pesoKg = pesoKg;}

    // Metodos
    public void actuailziarPeso(double nuevoPeso){
        this.pesoKg = nuevoPeso;
    }

    public void cumplirMes(){
        this.edadMeses = this.edadMeses + 1;
    }

    public boolean esCachorro(){
        return getEdadMeses() < 12;
    }

    // Metodo resumen 
    public String resumen() {
        return "ID: " + id + ", Nombre: " + nombre + ", Especie: " + especie +
                ", Raza: " + raza + ", Edad: " + edadMeses + " meses, Peso: " + pesoKg + " kg";
    }
}