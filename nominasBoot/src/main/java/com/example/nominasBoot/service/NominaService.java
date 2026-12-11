package com.example.nominasBoot.service;

import com.example.nominasBoot.modelo.Empleado;
import com.example.nominasBoot.modelo.Nomina;
import com.example.nominasBoot.repository.EmpleadoRepository;
import com.example.nominasBoot.repository.NominaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 * Capa de servicio con la lógica de negocio de la aplicación de nóminas
 * (patrón Service Layer). Los controladores delegan en esta clase y ella
 * accede a los datos a través de los repositorios.
 *
 * <p>El sueldo se obtiene sumando al sueldo base de la categoría 5000 euros
 * por cada año trabajado.</p>
 *
 * @author Juan Miguel Silva Martín
 * @version 2.0
 */
@Service
public class NominaService {

    /** Sueldos base correspondientes a las categorías del 1 al 10. */
    private static final int[] SUELDO_BASE = {
        50000, 70000, 90000, 110000, 130000,
        150000, 170000, 190000, 210000, 230000
    };

    /** Repositorio de empleados. */
    private final EmpleadoRepository empleadoRepository;

    /** Repositorio de nóminas. */
    private final NominaRepository nominaRepository;

    /**
     * Crea el servicio. Spring inyecta los repositorios (inyección de
     * dependencias por constructor).
     *
     * @param empleadoRepository repositorio de empleados
     * @param nominaRepository repositorio de nóminas
     */
    public NominaService(EmpleadoRepository empleadoRepository,
                         NominaRepository nominaRepository) {
        this.empleadoRepository = empleadoRepository;
        this.nominaRepository = nominaRepository;
    }

    /**
     * Recupera todos los empleados.
     *
     * @return lista con todos los empleados
     */
    public List<Empleado> listar() {
        return empleadoRepository.findAll();
    }

    /**
     * Filtra los empleados según los criterios indicados. Las cadenas vacías
     * se tratan como criterios no aplicados.
     *
     * @param dni DNI (o parte) del empleado, o null
     * @param nombre nombre (o parte) del empleado, o null
     * @param sexo sexo del empleado, o null
     * @param categoria categoría del empleado, o null
     * @param anyos años trabajados, o null
     * @return lista de empleados que cumplen los criterios
     */
    public List<Empleado> filtrar(String dni, String nombre, Character sexo,
                                  Integer categoria, Integer anyos) {
        return empleadoRepository.filtrar(vacioANull(dni), vacioANull(nombre),
                sexo, categoria, anyos);
    }

    /**
     * Calcula el sueldo de un empleado a partir de su categoría y sus años
     * trabajados.
     *
     * @param e empleado cuyo sueldo se desea calcular
     * @return sueldo calculado
     */
    public int sueldoCalculado(Empleado e) {
        return SUELDO_BASE[e.getCategoria() - 1] + 5000 * e.getAnyos();
    }

    /**
     * Obtiene la nómina almacenada de un empleado.
     *
     * @param dni DNI del empleado
     * @return importe de la nómina, o 0 si no existe
     */
    public int sueldoDe(String dni) {
        return nominaRepository.findById(dni)
                .map(n -> (int) n.getNomina())
                .orElse(0);
    }

    /**
     * Guarda (inserta o actualiza) la nómina de un empleado.
     *
     * @param dni DNI del empleado
     * @param importe importe de la nómina
     */
    public void guardarNomina(String dni, double importe) {
        nominaRepository.save(new Nomina(dni, importe));
    }

    /**
     * Busca un empleado por su DNI.
     *
     * @param dni DNI del empleado
     * @return el empleado, o vacío si no existe
     */
    public Optional<Empleado> buscarEmpleado(String dni) {
        return empleadoRepository.findById(dni);
    }

    /**
     * Convierte una cadena vacía o en blanco en {@code null}.
     *
     * @param s cadena a comprobar
     * @return la cadena sin espacios en los extremos, o null si está vacía
     */
    private String vacioANull(String s) {
        return (s == null || s.isBlank()) ? null : s.trim();
    }
}