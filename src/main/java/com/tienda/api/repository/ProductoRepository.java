package com.tienda.api.repository;

import com.tienda.api.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;
public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    //por el tiempo ya no pude implementar este metodo pero aqui lo dejo para demostrar que se
    //se puede agregar consultas
    @Query("SELECT p FROM Producto p WHERE p.precio > :precio")
    List<Producto> buscarProductosMasCarosQue(BigDecimal precio);
}
