package com.empresa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

import com.empresa.entity.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Integer> {
    @Query("select e from Reserva e where (:a is null or e.huesped.idHuesped = :a) and (:b is null or e.estadoReserva.idDataCatalogo = :b)")
    List<Reserva> consultar(@Param("a") Integer a, @Param("b") Integer b);
    @Query("select e.estadoReserva.descripcion, count(e) from Reserva e group by e.estadoReserva.descripcion")
    List<Object[]> reporte();
}
