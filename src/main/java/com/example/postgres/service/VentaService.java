package com.example.postgres.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.postgres.model.Venta;
import com.example.postgres.repository.VentaRepository;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class VentaService {
    @Autowired
	private VentaRepository repo;

	public List<Venta> getAll() {
		return repo.findAll();
	}

	/*public void save(Articulo articulos) {
		repo.save(articulos);
	}

	public Articulo getByid(Integer id) {
		return repo.findById(id).get();
	}

	public void delete(Integer id) {
		repo.deleteById(id);
	}*/
}