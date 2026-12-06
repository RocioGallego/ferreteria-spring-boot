package com.proyectoferreteria.Ferreteria.service;

import com.proyectoferreteria.Ferreteria.model.Producto;
import com.proyectoferreteria.Ferreteria.repository.IProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService implements IProductoService {

    private final IProductoRepository prodRepo; //Cuando lo usemos se desmarcará

    public ProductoService(IProductoRepository prodRepo) {
        this.prodRepo = prodRepo;
    }

    @Override
    public List<Producto> traerProductos() {
        return prodRepo.findAll(); //Devuelve la lista completa
    }


    @Override
    public Producto buscarProducto(Long codProd) {
        return prodRepo.findById(codProd).orElse(null);
    }

    @Override
    public Producto crearProducto(Producto prod) {

        //validación de que el producto no sea null
        if (prod == null) {
            return null;
        }

        //falta validar si cada uno de los elementos es null o no
        boolean valido = this.validarDatos(prod);

        if (valido == false) {
            return null;
        }

        //La id se genera automáticamente en la BD y con esto la devolvemos junto con el producto
        return prodRepo.save(prod);

    }

    @Override
    public Producto editarProducto(Long codProd, Producto prod) {

        //buscar si existe el producto
        Producto prodExistente = buscarProducto(codProd);

        //validación para saber si existe
        if (prodExistente == null) {
            return null;
        }
//falta validar si cada uno de los elementos es null o no
        boolean valido = this.validarDatos(prod);

        if (valido == false) {
            return null;
        }

        //Actualización de datos del producto
        prodExistente.setNombre(prod.getNombre());
        prodExistente.setMarca(prod.getMarca());
        prodExistente.setCategoria(prod.getCategoria());
        prodExistente.setStock(prod.getStock());
        prodExistente.setDescripcion(prod.getDescripcion());
        prodExistente.setPrecio(prod.getPrecio());

        return prodRepo.save(prodExistente);

    }

    @Override
    public boolean eliminarProducto(Long codProd) {

        //validación

        Producto prodExistente = buscarProducto(codProd);

        if (prodExistente == null) {
            return false;
        }

        prodRepo.delete(prodExistente);
        return true;
    }

    public boolean validarDatos(Producto prod) {

        if (prod.getNombre() == null || prod.getNombre().isBlank()) {
            return false;
        }

        if (prod.getMarca() == null || prod.getMarca().isBlank()) {
            return false;
        }

        if (prod.getCategoria() == null || prod.getCategoria().isBlank()) {
            return false;
        }

        if (prod.getPrecio() == null || prod.getPrecio() <= 0) {
            return false;
        }

        if (prod.getStock() < 0) {
            return false;
        }
        return true;
    }
}
