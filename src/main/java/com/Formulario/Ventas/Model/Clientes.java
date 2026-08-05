package com.Formulario.Ventas.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Clientes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clientesNombre;
    private String clientesApellido;

    public Clientes() {
    }

    public Clientes(String clientesNombre, String clientesApellido) {
        this.clientesNombre = clientesNombre;
        this.clientesApellido = clientesApellido;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getClientesNombre() {
        return clientesNombre;
    }

    public void setClientesNombre(String clientesNombre) {
        this.clientesNombre = clientesNombre;
    }

    public String getClientesApellido() {
        return clientesApellido;
    }

    public void setClientesApellido(String clientesApellido) {
        this.clientesApellido = clientesApellido;
    }
}
