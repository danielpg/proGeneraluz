package com.generaluz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.generaluz.entity.Mensaje;
import java.util.List;

public interface MensajeRepository extends JpaRepository<Mensaje, Integer> {
	List<Mensaje> findByNombreContainingOrEmailContaining(String nombre, String email);

}