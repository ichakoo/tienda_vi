package com.tienda.repositorio;

import com.tienda.domain.Producto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository
        extends JpaRepository<Producto, Integer> {

    //Se crea una consulta "derivada" para recuperar SOLO los registros de las productos activas
    public List<Producto> findByActivoTrue();

    //Se crea una consulta "derivada" para recuperar los productos que están en un rango de precios, ordenados por precios asc.
    public List<Producto> findByPrecioBetweenOrderByPrecioAsc(double precioInf, double precioSup);

    //Se crea una consulta "JPQL" para recuperar los productos que estan en un rango de precios, ordenados por precios asc.
    @Query(value = "SELECT p FROM Producto p WHERE p.precio BETWEEN :precioInf AND :precioSup ORDER BY p.precio ASC")
    public List<Producto> consultaJPQL(@Param("precioInf") double precioInf, @Param("precioSup") double precioSup);

    //Se crea una consulta "SQL" para recuperar los productos que estan en un rango de precios, ordenados por precios asc.
    @Query(nativeQuery = true,
            value = "SELECT * FROM producto p WHERE p.precio BETWEEN :precioInf AND :precioSup ORDER BY p.precio ASC")
    public List<Producto> consultaSQL(double precioInf, double precioSup);

    //Práctica #2 Consulta ampliada "JPQL" para recuperar los productos activos, de categorías activas.
    //con descripción que contenga un texto y que tengan una cantidad mínima de existencias. Las cuales van ordenadas por categoría y después por precio desc.
    @Query(value = "SELECT p FROM Producto p JOIN p.categoria c "
            + "WHERE p.activo = true AND c.activo = true "
            + "AND LOWER(p.descripcion) LIKE LOWER(CONCAT('%', :texto, '%')) "
            + "AND p.existencias >= :existenciasMin "
            + "ORDER BY c.descripcion ASC, p.precio DESC")
    public List<Producto> consultaAmpliada(@Param("texto") String texto,
            @Param("existenciasMin") int existenciasMin);

}
