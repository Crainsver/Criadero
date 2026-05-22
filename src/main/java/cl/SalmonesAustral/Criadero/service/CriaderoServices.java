package cl.SalmonesAustral.Criadero.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.SalmonesAustral.Criadero.modelo.Criadero;
import cl.SalmonesAustral.Criadero.repository.CriaderoRepository;
import cl.SalmonesAustral.Criadero.exception.ResourceNotFoundException;

@Service
public class CriaderoServices {

    @Autowired
    private CriaderoRepository criaderoRepository;


    // CRUD BÁSICO


    public List<Criadero> findAll() {
        return criaderoRepository.findAll();
    }

    public Criadero save(Criadero criadero) {
        return criaderoRepository.save(criadero);
    }

    public Optional<Criadero> findById(Long id) {
        return criaderoRepository.findById(id);
    }

    public Criadero update(Criadero criadero) {

        if (!criaderoRepository.existsById(criadero.getId())) {
            throw new ResourceNotFoundException("Criadero no existe con id: " + criadero.getId());
        }

        return criaderoRepository.save(criadero);
    }

    public void delete(Long id) {

        if (!criaderoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Criadero no existe con id: " + id);
        }

        criaderoRepository.deleteById(id);
    }

  
    // LÓGICA DE NEGOCIO
   

    public long count() {
        return criaderoRepository.count();
    }

    // Criaderos activos (ej: estado = true)
    public List<Criadero> findActivos() {
        return criaderoRepository.findByActivoTrue();
    }

    // Búsqueda por nombre
    public List<Criadero> findByNombre(String nombre) {
        return criaderoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    
    // MÉTODOS PERSONALIZADOS (TIPO V2)
  

    public long totalCriaderosCustom() {
        return criaderoRepository.totalCriaderos();
    }

}