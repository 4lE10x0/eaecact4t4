package com.crud.eaecact4t4.service;

import com.crud.eaecact4t4.dto.SubjectDTO;
import com.crud.eaecact4t4.entity.Subject;
import com.crud.eaecact4t4.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SubjectService {
    private final SubjectRepository repository;

    public List<Subject> findAll() { return repository.findAll(); }
    
    public Subject save(SubjectDTO dto) {
        Subject s = new Subject();
        s.setName(dto.getName());
        s.setCredits(dto.getCredits());
        return repository.save(s);
    }

    public void delete(Long id) { repository.deleteById(id); }

    public Subject update(Long id, SubjectDTO dto) {
        // Buscamos el existente o lanzamos una excepción si no existe
        Subject subject = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Materia no encontrada con ID: " + id));
    
        // Actualizamos los campos
        subject.setName(dto.getName());
        subject.setCredits(dto.getCredits());
    
        // Guardamos y retornamos
        return repository.save(subject);
    }
}