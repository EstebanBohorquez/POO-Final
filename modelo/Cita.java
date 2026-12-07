/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author estudiante
 */
public class Cita {
    private int numero;
    private String documento;
    private String nombre;
    private int edad;
    private String especialidad;
    private String jornada;
    private Medico medico;
    private String estado;//PROGRAMADA,REASIGNADA,PENDIENTE

    public Cita(String documento, String nombre, int edad, String especialidad, String jornada) {
        this.numero = 0;
        this.documento = documento;
        this.nombre = nombre;
        this.edad = edad;
        this.especialidad = especialidad;
        this.jornada = jornada;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getJornada() {
        return jornada;
    }

    public void setJornada(String jornada) {
        this.jornada = jornada;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Cita{" + "numero=" + numero + ", documento=" + documento + ", nombre=" + nombre + ", jornada=" + jornada + '}';
    }
    
}
