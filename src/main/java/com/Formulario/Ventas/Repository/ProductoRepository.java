package com.Formulario.Ventas.Repository;

import com.Formulario.Ventas.Model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
