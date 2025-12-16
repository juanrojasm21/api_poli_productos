// Capa de acceso a datos

package com.poli.apirest.apirest.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.poli.apirest.apirest.Entities.Producto;

// Interface que extiende de JpaRepository para gestionar la lectura y escritura de datos
public interface ProductoRepository extends JpaRepository<Producto, Long>{

}
