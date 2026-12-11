package com.example.nominasBoot.repository;

import com.example.nominasBoot.modelo.Nomina;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio de acceso a datos de las nóminas (patrón Repository).
 * Sustituye al antiguo {@code NominasDAO}.
 *
 * @author Juan Miguel Silva Martín
 * @version 2.0
 */
public interface NominaRepository extends JpaRepository<Nomina, String> {
}