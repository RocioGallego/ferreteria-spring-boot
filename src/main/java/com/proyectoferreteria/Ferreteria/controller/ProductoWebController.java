package com.proyectoferreteria.Ferreteria.controller;


import com.proyectoferreteria.Ferreteria.model.Producto;
import com.proyectoferreteria.Ferreteria.service.IProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller

@RequestMapping("/productos")
public class ProductoWebController {

    //Inyección de dependencias:

    private final IProductoService prodServ;

    public ProductoWebController(IProductoService prodServ) {
        this.prodServ = prodServ;
    }

    //Get para traer la lista de productos
    @GetMapping
    public String traerProductos(Model model) {
        model.addAttribute(
                "productos",
                prodServ.traerProductos()
        );
        return "productos/lista";
    }

    //Get para traer la página del formulario
    @GetMapping("/nuevo")

    public String mostrarFormulario(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("titulo", "Registrar Producto");

        return "productos/formulario";
    }

    //Post para guardar el producto que pongamos en el formulario
    @PostMapping("/crear")
    public String crearProducto(@ModelAttribute Producto producto, Model model) {
        Producto resultado;

        //Realizar validaciones
//Verificar si el código del producto es null o no, si ya existe, será una edición.
        if (producto.getCodProd() == null) {
            resultado = prodServ.crearProducto(producto);
        } else {
            resultado = prodServ.editarProducto(
                    producto.getCodProd(),
                    producto
            );
        }
//Verificar si sigue siendo null, no se puede crear ni editar
        if (resultado == null) {
            model.addAttribute("producto", producto);
            model.addAttribute(
                    "titulo",
                    producto.getCodProd() == null
                            //Podemos usar operador ternario, para elegir el título o usar if-else.
                            ? "Registrar producto"
                            : "Editar producto"

                    /* Forma con if:
                     if (producto.getCodProducto() == null){
                     titulo = "Registrar producto";
                     }else{
                    titulo = "Editar producto";
                    }
                    *
                    * */
            );
            model.addAttribute(
                    "error",
                    "Revise los datos. Nombre, marca y categoría son obligatorios. " +
                            "El precio debe ser mayor a cero y el stock no puede ser negativo."
            );

            return "productos/formulario";
        }
        return "redirect:/productos";
    }

    //Get para editar
    @GetMapping("/editar/{codProd}")

    public String mostrarFormularioEditar(
            @PathVariable Long codProd,
            Model model) {

        Producto producto = prodServ.buscarProducto(codProd);

        if (producto == null) {
            return "redirect:/productos";

        }

        model.addAttribute("producto", producto);
        model.addAttribute("titulo", "Editar producto");
        return "productos/formulario";
    }


    //Post para eliminar
    @PostMapping("/eliminar/{codProd}")

    public String eliminarProducto(@PathVariable Long codProd) {

        prodServ.eliminarProducto(codProd);

        return "redirect:/productos";
    }


}
