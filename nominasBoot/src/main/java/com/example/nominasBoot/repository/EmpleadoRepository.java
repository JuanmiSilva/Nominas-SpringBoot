package com.example.nominasBoot.repository;

import com.example.nominasBoot.modelo.Empleado;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Repositorio de acceso a datos de los empleados (patrón Repository).
 * Sustituye al antiguo {@code EmpleadoDAO}: Spring Data genera la
 * implementación en tiempo de ejecución.
 *
 * @author Juan Miguel Silva Martín
 * @version 2.0
 */
public interface EmpleadoRepository extends JpaRepository<Empleado, String> {

    /**
     * Filtra los empleados según los criterios indicados. Los criterios que
     * sean {@code null} no se aplican.
     *
     * @param dni DNI (o parte) del empleado, o null
     * @param nombre nombre (o parte) del empleado, o null
     * @param sexo sexo del empleado, o null
     * @param categoria categoría del empleado, o null
     * @param anyos años trabajados, o null
     * @return lista de empleados que cumplen todos los criterios
     */
    @Query("""
        SELECT e FROM Empleado e
        WHERE (:dni IS NULL OR e.dni LIKE CONCAT('%', :dni, '%'))
          AND (:nombre IS NULL OR e.nombre LIKE CONCAT('%', :nombre, '%'))
          AND (:sexo IS NULL OR e.sexo = :sexo)
          AND (:categoria IS NULL OR e.categoria = :categoria)
          AND (:anyos IS NULL OR e.anyos = :anyos)
        """)
    List<Empleado> filtrar(@Param("dni") String dni,
                           @Param("nombre") String nombre,
                           @Param("sexo") Character sexo,
                           @Param("categoria") Integer categoria,
                           @Param("anyos") Integer anyos);
}