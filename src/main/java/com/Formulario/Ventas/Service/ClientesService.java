package com.Formulario.Ventas.Service;

import com.Formulario.Ventas.Model.Clientes;
import com.Formulario.Ventas.Repository.ClientesRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientesService {
    private final ClientesRepository clientesRepository;

    public ClientesService(ClientesRepository clientesRepository) {
        this.clientesRepository = clientesRepository;

    }
//Lee los clientes Read
    public List<Clientes> listarClientes() {
        return clientesRepository.findAll();

    }
//Read
    public Optional<Clientes> buscarClientePorId(Long id) {
        return clientesRepository.findById(id);

    }
    //Crea Create y actualiza
    public Clientes guardarCliente(Clientes cliente) {
        return clientesRepository.save(cliente);

    }
//Elimina Delate
    public void eliminarCliente(Long id) {
        clientesRepository.deleteById(id);

    }
}
