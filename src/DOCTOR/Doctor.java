package DOCTOR;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author PC
 */
public class Doctor {

    protected Integer codigo;
    protected String nombreDcotor;
    protected String telefonoDoctor;
    protected String especialidad;

    public Doctor(Integer codigo, String nombreDcotor, String telefonoDoctor, String especialidad) {
        this.codigo = codigo;
        this.nombreDcotor = nombreDcotor;
        this.telefonoDoctor = telefonoDoctor;
        this.especialidad = especialidad;
    }

    public Doctor() {
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getNombreDcotor() {
        return nombreDcotor;
    }

    public void setNombreDcotor(String nombreDcotor) {
        this.nombreDcotor = nombreDcotor;
    }

    public String getTelefonoDoctor() {
        return telefonoDoctor;
    }

    public void setTelefonoDoctor(String telefonoDoctor) {
        this.telefonoDoctor = telefonoDoctor;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    
    
}
