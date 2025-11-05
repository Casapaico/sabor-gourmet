package com.restaurant.saborgourmet.service;

import com.restaurant.saborgourmet.model.Plato;
import com.restaurant.saborgourmet.repository.PlatoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PlatoService {

    @Autowired
    private PlatoRepository platoRepository;

    public List<Plato> listarTodos() {
        return platoRepository.findAll();
    }

    public List<Plato> listarActivos() {
        return platoRepository.findByEstadoTrue();
    }

    public List<Plato> listarPorTipo(Plato.TipoPlato tipo) {
        return platoRepository.findByTipo(tipo);
    }

    public Optional<Plato> buscarPorId(Long id) {
        return platoRepository.findById(id);
    }

    public Plato guardar(Plato plato) {
        return platoRepository.save(plato);
    }

    public void eliminar(Long id) {
        platoRepository.deleteById(id);
    }

    public Plato desactivar(Long id) {
        Plato plato = platoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plato no encontrado"));
        plato.setEstado(false);
        return platoRepository.save(plato);
    }
}
