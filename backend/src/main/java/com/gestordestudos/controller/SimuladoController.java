package com.gestordestudos.controller;

import com.gestordestudos.model.Simulado;
import com.gestordestudos.repository.SimuladoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/simulados")
public class SimuladoController {
    @Autowired
    private SimuladoRepository simuladoRepository;

    @GetMapping("/usuario/{usuarioId}")
    public List<Simulado> listarPorUsuario(@PathVariable Long usuarioId) {
        return simuladoRepository.findByUsuarioId(usuarioId);
    }

    @PostMapping
    public Simulado criar(@RequestBody Simulado simulado) {
        return simuladoRepository.save(simulado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Simulado> atualizar(@PathVariable Long id, @RequestBody Simulado simulado) {
        Optional<Simulado> simuladoOpt = simuladoRepository.findById(id);
        if (simuladoOpt.isPresent()) {
            Simulado s = simuladoOpt.get();
            s.setTitulo(simulado.getTitulo());
            s.setData(simulado.getData());
            s.setNota(simulado.getNota());
            return ResponseEntity.ok(simuladoRepository.save(s));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (simuladoRepository.existsById(id)) {
            simuladoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
