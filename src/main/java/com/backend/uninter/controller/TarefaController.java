package com.backend.uninter.controller;

import com.backend.uninter.domain.model.Tarefa;
import com.backend.uninter.service.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaController {
    @Autowired
    private TarefaService tarefaService;

    @PostMapping
    public ResponseEntity<Tarefa> criarTarefa(@RequestBody Tarefa tarefa) {
        if (tarefa.getNome() == null || tarefa.getNome().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        if (tarefa.getResponsavel() == null || tarefa.getResponsavel().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        if (tarefa.getDataEntrega() == null) {
            return ResponseEntity.badRequest().build();
        }

        Tarefa novaTarefa = tarefaService.salvar(tarefa);

        return ResponseEntity.status(HttpStatus.CREATED).body(novaTarefa);
    }

    @GetMapping
    public ResponseEntity<List<Tarefa>> listarTarefas() {
        List<Tarefa> tarefas = tarefaService.listarTodas();

        return ResponseEntity.ok(tarefas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarTarefaPorId(@PathVariable Long id) {
        Optional<Tarefa> tarefa = tarefaService.buscarPorId(id);

        if (tarefa.isPresent()) {
            return ResponseEntity.ok(tarefa.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa tarefaAtualizada) {
        if (tarefaAtualizada.getNome() == null || tarefaAtualizada.getNome().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        if (tarefaAtualizada.getResponsavel() == null || tarefaAtualizada.getResponsavel().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        if (tarefaAtualizada.getDataEntrega() == null) {
            return ResponseEntity.badRequest().build();
        }

        if (!tarefaService.existePorId(id)) {
            return ResponseEntity.notFound().build();
        }

        Tarefa tarefa = tarefaService.atualizar(id, tarefaAtualizada);

        return ResponseEntity.ok(tarefa);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTarefa(@PathVariable Long id) {
        if (!tarefaService.existePorId(id)) {
            return ResponseEntity.notFound().build();
        }

        boolean deletado = tarefaService.deletar(id);

        if (deletado) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}