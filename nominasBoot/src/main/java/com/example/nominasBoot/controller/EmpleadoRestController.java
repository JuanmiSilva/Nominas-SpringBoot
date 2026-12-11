package com.example.nominasBoot.controller;

import com.example.nominasBoot.modelo.Empleado;
import com.example.nominasBoot.service.NominaService;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/**
 * Controlador REST de la aplicación de nóminas. Expone los datos de los
 * empleados en formato JSON bajo la ruta {@code /api/empleados}.
 *
 * @author Juan Miguel Silva Martín
 * @version 2.0
 */
@RestController
@RequestMapping("/api/empleados")
public class EmpleadoRestController {

    /** Servicio con la lógica de negocio. */
    private final NominaService service;

    /**
     * Crea el controlador. Spring inyecta el servicio.
     *
     * @param service servicio de nóminas
     */
    public EmpleadoRestController(NominaService service) {
        this.service = service;
    }

    /**
     * Devuelve todos los empleados.
     *
     * @return lista de empleados en JSON
     */
    @GetMapping
    public List<Empleado> listar() {
        return service.listar();
    }

    /**
     * Devuelve los empleados que cumplen los criterios indicados.
     *
     * @param dni DNI (o parte) del empleado
     * @param nombre nombre (o parte) del empleado
     * @param sexo sexo del empleado ('M' o 'F')
     * @param categoria categoría del empleado
     * @param anyos años trabajados
     * @return lista de empleados filtrada, en JSON
     */
    @GetMapping("/filtrar")
    public List<Empleado> filtrar(@RequestParam(required = false) String dni,
                                  @RequestParam(required = false) String nombre,
                                  @RequestParam(required = false) Character sexo,
                                  @RequestParam(required = false) Integer categoria,
                                  @RequestParam(required = false) Integer anyos) {
        return service.filtrar(dni, nombre, sexo, categoria, anyos);
    }

    /**
     * Devuelve un empleado por su DNI.
     *
     * @param dni DNI del empleado
     * @return empleado en JSON
     * @throws ResponseStatusException 404 si el empleado no existe
     */
    @GetMapping("/{dni}")
    public Empleado empleado(@PathVariable String dni) {
        return service.buscarEmpleado(dni).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No existe el empleado con dni " + dni));
    }

    /**
     * Devuelve el sueldo almacenado de un empleado.
     *
     * @param dni DNI del empleado
     * @return objeto JSON con las claves {@code dni} y {@code sueldo}
     * @throws ResponseStatusException 404 si no hay nómina para ese DNI
     */
    @GetMapping("/{dni}/salario")
    public Map<String, Object> salario(@PathVariable String dni) {
        int sueldo = service.sueldoDe(dni);
        if (sueldo == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "No se ha encontrado salario para el dni " + dni);
        }
        return Map.of("dni", dni, "sueldo", sueldo);
    }
}