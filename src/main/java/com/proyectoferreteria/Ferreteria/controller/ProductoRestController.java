package com.proyectoferreteria.Ferreteria.controller;


import com.proyectoferreteria.Ferreteria.model.Producto;
import com.proyectoferreteria.Ferreteria.service.IProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos") //Indica cual será nuestra URL


public class ProductoRestController {

    //Creación de la instancia. Inyección de la dependencia junto con el constructor
    private final IProductoService prodServ;

    public ProductoRestController(IProductoService prodServ) {
        this.prodServ = prodServ;
    }

    //Comenzar con endPoints


    //READ
    @GetMapping
    public List<Producto> traerProductos() {
        return prodServ.traerProductos(); //Llamo al Service

    }

//READ DE PRODUCTO ESPECÍFICO

    @GetMapping("/{codProd}")

    public ResponseEntity<?> buscarProducto(@PathVariable Long codProd) {
        Producto prod = prodServ.buscarProducto(codProd);

        if (prod == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se encuentra un producto con ese código");
        }

        return ResponseEntity.ok(prod);
    }

//CREATE

    @PostMapping
    public ResponseEntity<?> crearProducto(@RequestBody Producto prod) {

        Producto productoCreado = prodServ.crearProducto(prod);

        if (productoCreado == null)
            return ResponseEntity.badRequest()
                    .body("Los datos del producto no son válidos");

        //Si el producto se ha podido crear:
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productoCreado);
    }

    //UPDATE
    @PutMapping("/{codProd}")
    public ResponseEntity<?> editarProducto (@PathVariable Long codProd,
                                             @RequestBody Producto prodModificado){
Producto prodEditado = prodServ.editarProducto(codProd,prodModificado);
        if (prodEditado == null)
            return ResponseEntity.badRequest()
                    .body("No fue posible editar el producto");

        return ResponseEntity.ok(prodEditado);
    }

    //DELETE
    @DeleteMapping("/{codProd}")
    public ResponseEntity<String> eliminarProducto(@PathVariable Long codProd){

        boolean eliminado = prodServ.eliminarProducto(codProd);

        if(eliminado==false){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se encuentró un producto con el código: " + codProd);
        }

        return ResponseEntity.ok("Producto eliminado correctamente.");
    }





}
