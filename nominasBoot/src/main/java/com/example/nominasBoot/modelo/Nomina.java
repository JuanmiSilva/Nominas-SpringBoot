package com.example.nominasBoot.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad que representa la nómina almacenada de un empleado, en la tabla
 * {@code nominas}.
 *
 * <p>El cálculo del sueldo no se realiza aquí, sino en
 * {@link com.example.nominasBoot.service.NominaService}.</p>
 *
 * @author Juan Miguel Silva Martín
 * @version 2.0
 * @see Empleado
 */
@Entity
@Table(name = "nominas")
public class Nomina {

    /** DNI del empleado al que pertenece la nómina. Es la clave primaria. */
    @Id
    @Column(name = "dni")
    private String dni;

    /** Importe de la nómina. */
    @Column(name = "nomina")
    private double nomina;

    /**
     * Constructor sin argumentos, necesario para JPA.
     */
    protected Nomina() {
    }

    /**
     * Crea una nómina para un empleado.
     *
     * @param dni DNI del empleado
     * @param nomina importe de la nómina
     */
    public Nomina(String dni, double nomina) {
        this.dni = dni;
        this.nomina = nomina;
    }

    /**
     * Obtiene el DNI del empleado.
     *
     * @return DNI del empleado
     */
    public String getDni() {
        return dni;
    }

    /**
     * Obtiene el importe de la nómina.
     *
     * @return importe de la nómina
     */
    public double getNomina() {
        return nomina;
    }

    /**
     * Establece el importe de la nómina.
     *
     * @param nomina nuevo importe
     */
    public void setNomina(double nomina) {
        this.nomina = nomina;
    }
}