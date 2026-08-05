package com.Formulario.Ventas.Repository;

import com.Formulario.Ventas.Model.Clientes;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientesRepository extends JpaRepository<Clientes, Long> {

    List<Clientes> findByClientesNombre(String clientesNombre);
    List<Clientes> findByClientesApellido(String clientesApellido);
}
