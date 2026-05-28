/*package com.example.postgres.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.postgres.model.Venta;

public interface VentaRepository extends JpaRepository<Venta, Integer>{
    
}*/

package com.example.postgres.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.postgres.model.Venta; // O donde sea que esté tu entidad Venta

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {
    // Tus métodos personalizados si los hay
}