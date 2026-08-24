package br.com.etechoracio.ingressos.controller;

import br.com.etechoracio.ingressos.entity.Sala;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/salas")

public class SalaController {

    private final List<Long> idsExistentes = new ArrayList<>(List.of(1L, 2L, 3L, 4L, 5L));
    private Long gerarIdAleatorio() {
        return new Random().nextLong(5) + 1;
    }

    // Implementação do seu código

    @GetMapping
    public List<Sala> listar() {
        Sala sala1 = Sala.builder()
                .id(gerarIdAleatorio())
                .nome("Sala 1")
                .preco(20.85)
                .dataDeExclusao(LocalDate.of(2026,05,04))
                .build();
        return List.of(sala1);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sala> buscarPorId(@PathVariable Long id){
        if(idsExistentes.contains(id)) {
                    Sala sala1 = Sala.builder()
                    .id(gerarIdAleatorio())
                    .nome("Sala 1")
                    .preco(20.85)
                    .dataDeExclusao(LocalDate.of(2026,05,04))
                    .build();
            return ResponseEntity.ok(sala1);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Sala> cadastrar(@RequestBody Sala sala){
        if (sala.getPreco() <= 0) {
            return ResponseEntity.badRequest().build();
        }
        if (sala.getNome() == null) {
            return ResponseEntity.badRequest().build();
        }
        sala.setId(67L);
        return ResponseEntity.status(HttpStatus.CREATED).body(sala);
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if(idsExistentes.contains(id)) {
            Sala salaExcluida = Sala.builder()
                .id(id)
                .dataDeExclusao(LocalDate.now())
                .build();
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}


