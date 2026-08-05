package com.Formulario.Ventas.Service;

import com.Formulario.Ventas.Dto.ItemCompraRequest;
import com.Formulario.Ventas.Model.Clientes;
import com.Formulario.Ventas.Model.Compras;
import com.Formulario.Ventas.Model.DetalleCompra;
import com.Formulario.Ventas.Model.Producto;
import com.Formulario.Ventas.Repository.ClientesRepository;
import com.Formulario.Ventas.Repository.ComprasRepository;
import com.Formulario.Ventas.Repository.ProductoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ComprasService {
    private final ComprasRepository comprasRepository;
    private final ClientesRepository clientesRepository;
    private final ProductoRepository productoRepository;

    public ComprasService(
            ComprasRepository comprasRepository,
            ClientesRepository clientesRepository,
            ProductoRepository productoRepository
    ) {
        this.comprasRepository = comprasRepository;
        this.clientesRepository = clientesRepository;
        this.productoRepository = productoRepository;
    }

    public List<Compras> listarCompras() {
        return comprasRepository.findAll();
    }

    public Optional<Compras> buscarCompraPorId(Long id) {
        return comprasRepository.findById(id);
    }

    @Transactional
    public Compras crearCompra(Long clienteId, List<ItemCompraRequest> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("La compra debe tener al menos un producto");
        }

        Clientes cliente = clientesRepository.findById(clienteId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));

        Compras compra = new Compras(cliente);
        BigDecimal total = BigDecimal.ZERO;

        for (ItemCompraRequest item : items) {
            if (item.getCantidad() <= 0) {
                throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
            }

            Producto producto = productoRepository.findById(item.getProductoId())
                    .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));

            if (producto.getPrecio() == null) {
                throw new IllegalArgumentException("El producto no tiene precio asignado");
            }

            if (producto.getCantidad() < item.getCantidad()) {
                throw new IllegalArgumentException("No hay stock suficiente para " + producto.getNombreProducto());
            }

            producto.setCantidad(producto.getCantidad() - item.getCantidad());

            BigDecimal subtotal = producto.getPrecio().multiply(BigDecimal.valueOf(item.getCantidad()));
            DetalleCompra detalle = new DetalleCompra(producto, item.getCantidad(), producto.getPrecio(), subtotal);

            compra.agregarDetalle(detalle);
            total = total.add(subtotal);
        }

        compra.setTotal(total);
        return comprasRepository.save(compra);
    }

    public void eliminarCompra(Long id) {
        comprasRepository.deleteById(id);
    }
}
