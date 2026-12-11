package com.example.nominasBoot.controller;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

/**
 * Gestor centralizado de excepciones del controlador MVC
 * ({@link EmpleadoController}). Convierte los errores en la vista
 * {@code error} con un mensaje para el usuario.
 *
 * <p>Está limitado a {@code EmpleadoController}, de modo que los errores del
 * controlador REST ({@link EmpleadoRestController}) no pasan por aquí y se
 * devuelven en JSON con su código HTTP.</p>
 *
 * @author Juan Miguel Silva Martín
 * @version 2.0
 */
@ControllerAdvice(assignableTypes = EmpleadoController.class)
public class GlobalExceptionHandler {

    /**
     * Gestiona los parámetros que no se pueden convertir al tipo esperado
     * (por ejemplo, texto en un campo numérico).
     *
     * @param model modelo donde se deja el atributo {@code mensaje}
     * @return nombre de la vista {@code error}
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String datosNoNumericos(Model model) {
        model.addAttribute("mensaje", "Categoría y años deben ser numéricos");
        return "error";
    }

    /**
     * Gestiona los datos de empleado no válidos.
     *
     * @param model modelo donde se deja el atributo {@code mensaje}
     * @return nombre de la vista {@code error}
     */
    @ExceptionHandler(DatosNoCorrectosException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String datosIncorrectos(Model model) {
        model.addAttribute("mensaje", "Los datos no son correctos");
        return "error";
    }
}