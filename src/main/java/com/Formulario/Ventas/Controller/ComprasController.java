package com.Formulario.Ventas.Controller;

import com.Formulario.Ventas.Dto.ItemCompraRequest;
import com.Formulario.Ventas.Model.Compras;
import com.Formulario.Ventas.Service.ComprasService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/compras")
public class ComprasController {

    private final ComprasService comprasService;

    public ComprasController(ComprasService comprasService) {
        this.comprasService = comprasService;
    }

    @GetMapping
    public List<Compras> listarCompras() {
        return comprasService.listarCompras();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Compras> buscarCompraPorId(@PathVariable Long id) {
        return comprasService.buscarCompraPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Compras> crearCompra(@RequestBody CompraRequest request) {
        Compras compra = comprasService.crearCompra(request.getClienteId(), request.getItems());
        return ResponseEntity.status(HttpStatus.CREATED).body(compra);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCompra(@PathVariable Long id) {
        return comprasService.buscarCompraPorId(id)
                .map(existente -> {
                    comprasService.eliminarCompra(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DTO interno para la solicitud de creación de compra
    public static class CompraRequest {
        private Long clienteId;
        private List<ItemCompraRequest> items;

        public Long getClienteId() {
            return clienteId;
        }

        public void setClienteId(Long clienteId) {
            this.clienteId = clienteId;
        }

        public List<ItemCompraRequest> getItems() {
            return items;
        }

        public void setItems(List<ItemCompraRequest> items) {
            this.items = items;
        }
    }
}
