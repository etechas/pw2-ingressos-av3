package br.com.etechoracio.ingressos.controller;

import br.com.etechoracio.ingressos.entity.Sala;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/salas")
public class SalaController {

    private List<Long> idsExistentes = new ArrayList<>(List.of(1L, 2L, 3L, 4L, 5L));

    private Long gerarIdAleatorio() {
        return new Random().nextLong(5) + 1;
    }

    @GetMapping
    public List<Sala> listar() {
        Sala sala1 = Sala.builder()
                .id(1L)
                .nome("Sala 1")
                .preco(30.0)
                .build();

        Sala sala2 = Sala.builder()
                .id(2L)
                .nome("Sala 2")
                .preco(40.0)
                .build();

        return List.of(sala1, sala2);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sala> buscarPorId(@PathVariable Long id) {
        if (idsExistentes.contains(id)) {
            Sala sala = Sala.builder()
                    .id(id)
                    .nome("Sala " + id)
                    .preco(30.0)
                    .build();

            return ResponseEntity.ok(sala);
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Sala> cadastrar(@RequestBody Sala sala) {
        if (sala.getPreco() <= 0) {
            return ResponseEntity.badRequest().build();
        }

        if (sala.getNome() == null) {
            return ResponseEntity.badRequest().build();
        }

        sala.setId(gerarIdAleatorio());

        return ResponseEntity.status(HttpStatus.CREATED).body(sala);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sala> atualizar(@RequestBody Sala sala,
                                          @PathVariable Long id) {
        if (idsExistentes.contains(id)) {

            if (sala.getPreco() <= 0) {
                return ResponseEntity.badRequest().build();
            }

            if (sala.getNome() == null) {
                return ResponseEntity.badRequest().build();
            }

            return ResponseEntity.ok(sala);
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (idsExistentes.contains(id)) {
            return ResponseEntity.ok().build();
        }

        return ResponseEntity.notFound().build();
    }
}