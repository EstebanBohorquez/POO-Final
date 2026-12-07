/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;

/**
 *
 * @author estudiante
 */
public class Medico {
    private String codigo;
    private String nombre;
    private String especialidad;//GENERAL PEDIATRIA ODONTOLOGIA
    private String jornada;//MAÑANA TARDE
    private int cupos;
    private String estado;//ACTIVO INCAPACITADO
    private ArrayList<Cita> programadas;

    public Medico(String codigo, String nombre, String especialidad, String jornada, int cupos) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.jornada = jornada;
        this.cupos = cupos;
        this.estado="ACTIVO";

        this.programadas=new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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

    public int getCupos() {
        return cupos;
    }

    public void setCupos(int cupos) {
        this.cupos = cupos;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public ArrayList<Cita> getProgramadas() {
        return programadas;
    }

    public void setProgramadas(ArrayList<Cita> programadas) {
        this.programadas = programadas;
    }



    @Override
    public String toString() {
        String mensaje= "{" + "codigo=" + codigo + ", nombre=" + nombre + ", cupos=" + cupos + ", estado=" + estado + '}';
        mensaje+="Citas programadas: ";
        for (Cita c:programadas){
            mensaje += " " +c+ " ";
        }
        return mensaje;
    }
    
    
           
}
