package com.example.nominasBoot.modelo;

import com.example.nominasBoot.controller.DatosNoCorrectosException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * Entidad que representa a un empleado de la empresa, almacenado en la tabla
 * {@code empleados}.
 *
 * <p>Hereda de {@link Persona} los datos identificativos y añade la categoría
 * profesional y los años trabajados, que se utilizan para calcular su
 * nómina.</p>
 *
 * @author Juan Miguel Silva Martín
 * @version 2.0
 * @see Persona
 * @see Nomina
 */
@Entity
@Table(name = "empleados")
public class Empleado extends Persona {

    /** Categoría profesional del empleado, comprendida entre 1 y 10. */
    @Column(name = "categoria")
    private int categoria;

    /** Número de años trabajados en la empresa. */
    @Column(name = "anyos")
    public int anyos;

    /**
     * Constructor sin argumentos, necesario para JPA.
     */
    protected Empleado() {
    }

    /**
     * Crea un empleado con todos sus datos.
     *
     * @param dni documento nacional de identidad
     * @param nombre nombre completo del empleado
     * @param sexo sexo del empleado ('M' o 'F')
     * @param categoria categoría profesional, entre 1 y 10
     * @param anyos años trabajados, mayor o igual que 0
     * @throws DatosNoCorrectosException si la categoría no está entre 1 y 10 o
     * si los años trabajados son negativos
     */
    public Empleado(String dni, String nombre, char sexo, int categoria, int anyos)
            throws DatosNoCorrectosException {
        super(dni, nombre, sexo);
        setCategoria(categoria);
        setAnyos(anyos);
    }

    /**
     * Establece la categoría profesional del empleado.
     *
     * @param categoria nueva categoría profesional
     * @throws DatosNoCorrectosException si la categoría no está comprendida
     * entre 1 y 10
     */
    public void setCategoria(int categoria) throws DatosNoCorrectosException {
        if (categoria < 1 || categoria > 10) {
            throw new DatosNoCorrectosException();
        }
        this.categoria = categoria;
    }

    /**
     * Establece los años trabajados por el empleado.
     *
     * @param anyos número de años trabajados
     * @throws DatosNoCorrectosException si los años son negativos
     */
    public void setAnyos(int anyos) throws DatosNoCorrectosException {
        if (anyos < 0) {
            throw new DatosNoCorrectosException();
        }
        this.anyos = anyos;
    }

    /**
     * Obtiene la categoría profesional del empleado.
     *
     * @return categoría profesional
     */
    public int getCategoria() {
        return categoria;
    }

    /**
     * Obtiene los años trabajados por el empleado.
     *
     * @return años trabajados
     */
    public int getAnyos() {
        return anyos;
    }
}