package com.gestordestudos.controller;

import com.gestordestudos.model.Materia;
import com.gestordestudos.repository.MateriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/materias")
public class MateriaController {
    @Autowired
    private MateriaRepository materiaRepository;

    @GetMapping("/usuario/{usuarioId}")
    public List<Materia> listarPorUsuario(@PathVariable Long usuarioId) {
        return materiaRepository.findByUsuarioId(usuarioId);
    }

    @PostMapping
    public Materia criar(@RequestBody Materia materia) {
        return materiaRepository.save(materia);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Materia> atualizar(@PathVariable Long id, @RequestBody Materia materia) {
        Optional<Materia> materiaOpt = materiaRepository.findById(id);
        if (materiaOpt.isPresent()) {
            Materia m = materiaOpt.get();
            m.setNome(materia.getNome());
            return ResponseEntity.ok(materiaRepository.save(m));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (materiaRepository.existsById(id)) {
            materiaRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
