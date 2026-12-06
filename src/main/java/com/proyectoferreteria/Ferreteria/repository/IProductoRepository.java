package com.proyectoferreteria.Ferreteria.repository;

import com.proyectoferreteria.Ferreteria.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IProductoRepository extends JpaRepository <Producto,Long>{
}
