package com.example.nominasBoot.controller;

import com.example.nominasBoot.service.NominaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Controlador MVC de la aplicación de nóminas. Atiende las peticiones GET
 * dirigidas a {@code /empleados}, carga los datos necesarios a través de
 * {@link NominaService} y devuelve el nombre de la vista Thymeleaf
 * correspondiente.
 *
 * <p>Rutas admitidas:</p>
 * <ul>
 * <li>{@code /empleados/listar}: muestra todos los empleados.</li>
 * <li>{@code /empleados/salario}: formulario para pedir un DNI.</li>
 * <li>{@code /empleados/mostrarSalario}: muestra el salario de un
 * empleado.</li>
 * <li>{@code /empleados/modificar}: formulario de filtrado.</li>
 * <li>{@code /empleados/filtrado}: muestra los empleados que cumplen los
 * criterios indicados.</li>
 * </ul>
 *
 * @author Juan Miguel Silva Martín
 * @version 2.0
 * @see EmpleadoRestController
 */
@Controller
@RequestMapping("/empleados")
public class EmpleadoController {

    /** Servicio con la lógica de negocio. */
    private final NominaService service;

    /**
     * Crea el controlador. Spring inyecta el servicio (inyección de
     * dependencias por constructor).
     *
     * @param service servicio de nóminas
     */
    public EmpleadoController(NominaService service) {
        this.service = service;
    }

    /**
     * Muestra todos los empleados.
     *
     * @param model modelo donde se deja el atributo {@code lista}
     * @return nombre de la vista {@code listar}
     */
    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("lista", service.listar());
        return "listar";
    }

    /**
     * Muestra el formulario para pedir el DNI de un empleado.
     *
     * @return nombre de la vista {@code salario}
     */
    @GetMapping("/salario")
    public String salario() {
        return "salario";
    }

    /**
     * Muestra el salario del empleado indicado.
     *
     * @param dni DNI del empleado
     * @param model modelo donde se dejan los atributos {@code sueldo} y
     * {@code dni}
     * @return nombre de la vista {@code mostrarSalario}
     */
    @GetMapping("/mostrarSalario")
    public String mostrarSalario(@RequestParam String dni, Model model) {
        model.addAttribute("sueldo", service.sueldoDe(dni));
        model.addAttribute("dni", dni);
        return "mostrarSalario";
    }

    /**
     * Muestra el formulario de filtrado de empleados.
     *
     * @return nombre de la vista {@code modificar}
     */
    @GetMapping("/modificar")
    public String modificar() {
        return "modificar";
    }

    /**
     * Muestra los empleados que cumplen los criterios indicados. Los
     * parámetros no informados no se aplican.
     *
     * @param dni DNI (o parte) del empleado
     * @param nombre nombre (o parte) del empleado
     * @param sexo sexo del empleado ('M' o 'F')
     * @param categoria categoría del empleado
     * @param anyos años trabajados
     * @param model modelo donde se deja el atributo {@code lista}
     * @return nombre de la vista {@code listar}
     */
    @GetMapping("/filtrado")
    public String filtrado(@RequestParam(required = false) String dni,
                           @RequestParam(required = false) String nombre,
                           @RequestParam(required = false) String sexo,
                           @RequestParam(required = false) Integer categoria,
                           @RequestParam(required = false) Integer anyos,
                           Model model) {

        Character sexoChar = (sexo != null && !sexo.isBlank())
                ? Character.toUpperCase(sexo.trim().charAt(0)) : null;

        model.addAttribute("lista",
                service.filtrar(dni, nombre, sexoChar, categoria, anyos));
        return "listar";
    }
}