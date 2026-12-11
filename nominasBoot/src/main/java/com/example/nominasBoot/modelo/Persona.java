package com.example.nominasBoot.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

/**
 * Representa a una persona mediante sus datos identificativos básicos.
 *
 * <p>Actúa como superclase de {@link Empleado}. Al estar anotada con
 * {@code @MappedSuperclass}, sus atributos se mapean como columnas de la tabla
 * de las entidades que la heredan.</p>
 *
 * @author Juan Miguel Silva Martín
 * @version 2.0
 * @see Empleado
 */
@MappedSuperclass
public class Persona {

    /** Documento nacional de identidad. Es la clave primaria. */
    @Id
    @Column(name = "dni")
    public String dni;

    /** Nombre completo de la persona. */
    @Column(name = "nombre")
    public String nombre;

    /** Sexo de la persona: 'M' o 'F'. */
    @Column(name = "sexo")
    public char sexo;

    /**
     * Constructor sin argumentos, necesario para JPA.
     */
    protected Persona() {
    }

    /**
     * Crea una persona con todos sus datos identificativos.
     *
     * @param dni documento nacional de identidad
     * @param nombre nombre completo de la persona
     * @param sexo sexo de la persona ('M' o 'F')
     */
    public Persona(String dni, String nombre, char sexo) {
        this.dni = dni;
        this.nombre = nombre;
        this.sexo = sexo;
    }

    /**
     * Obtiene el DNI de la persona.
     *
     * @return documento nacional de identidad
     */
    public String getDni() {
        return dni;
    }

    /**
     * Obtiene el nombre de la persona.
     *
     * @return nombre completo
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el sexo de la persona.
     *
     * @return 'M' o 'F'
     */
    public char getSexo() {
        return sexo;
    }

    /**
     * Establece el DNI de la persona.
     *
     * @param dni nuevo documento nacional de identidad
     */
    public void setDni(String dni) {
        this.dni = dni;
    }
}