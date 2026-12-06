package com.proyectoferreteria.Ferreteria.service;
import com.proyectoferreteria.Ferreteria.model.Producto;
import java.util.List;
public interface IProductoService {

    //Métodos para hacer el CRUD

    //READ
    List<Producto> traerProductos();
    Producto buscarProducto (Long codProd);

    //CREATE
    Producto crearProducto (Producto prod);

    //UPDATE
    Producto editarProducto (Long codProd, Producto prod);

    //DELETE
    boolean eliminarProducto (Long codProd);





}
