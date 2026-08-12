package com.example.stock.resource;

import com.example.stock.dto.StockProductoResponse;
import com.example.stock.entity.Producto;
import com.example.stock.repository.ProductoRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/api/productos")
@Produces(MediaType.APPLICATION_JSON)
public class ProductoResource {

    @Inject
    ProductoRepository productoRepository;

    @GET
    public List<Producto> listarProductos() {
        return productoRepository.listAll();
    }

    @GET
    @Path("/{sku}/stock")
    public StockProductoResponse consultarStockPorSku(@PathParam("sku") String sku) {
        // Completar el método para consultar el stock de un producto por su SKU
        return productoRepository.buscarPorSku(sku)
                .map(producto -> new StockProductoResponse(
                        producto.getSku(),
                        producto.getNombre(),
                        producto.getStock(),
                        producto.getPrecio().doubleValue()
                ))
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));
    }

    @GET
    @Path("/stock-bajo/{umbral}")
    public List<StockProductoResponse> listarStockBajo(@PathParam("umbral") Integer umbral) {
        // Completar el método para listar productos con stock bajo un umbral
        return productoRepository.listarConStockMenorIgualA(umbral)
                .stream()
                .map(producto -> new StockProductoResponse(
                        producto.getSku(),
                        producto.getNombre(),
                        producto.getStock(),
                        producto.getPrecio().doubleValue()
                ))
                .toList();
    }
}
