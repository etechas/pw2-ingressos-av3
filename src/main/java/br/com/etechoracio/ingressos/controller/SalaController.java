package br.com.etechoracio.ingressos.controller;

import br.com.etechoracio.ingressos.model.Sala;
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

    private List<Long> idsExistentes =
            new ArrayList<>(List.of(1L, 2L, 3L, 4L, 5L));

    private List<Sala> salas = new ArrayList<>();


    // Implementação do código
    private Long gerarIdAleatorio() {

        Long id;

        do {
            id = new Random().nextLong(100) + 1;
        } while (idsExistentes.contains(id));

        return id;
    }

    // a) Inserção de uma sala
    @PostMapping
    public ResponseEntity<Sala> inserir(@RequestBody Sala sala) {

        // Preço menor ou igual a zero
        if (sala.getPreco() == null || sala.getPreco() <= 0) {
            return ResponseEntity.badRequest().build();
        }

        // Nome não informado
        if (sala.getNome() == null || sala.getNome().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        // Gera o ID aleatoriamente
        Long id = gerarIdAleatorio();

        sala.setId(id);
        idsExistentes.add(id);
        salas.add(sala);

        return ResponseEntity.status(HttpStatus.CREATED).body(sala);
    }

    // b) Listagem de salas
    @GetMapping
    public ResponseEntity<List<Sala>> listar() {

        return ResponseEntity.ok(salas);
    }

    // c) Busca de sala por ID
    @GetMapping("/{id}")
    public ResponseEntity<Sala> buscarPorId(@PathVariable Long id) {

        if (!idsExistentes.contains(id)) {
            return ResponseEntity.notFound().build();
        }

        for (Sala sala : salas) {

            if (sala.getId().equals(id) &&
                    sala.getDataExclusao() == null) {

                return ResponseEntity.ok(sala);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // d) Atualização de sala por ID
    @PutMapping("/{id}")
    public ResponseEntity<Sala> atualizar(
            @PathVariable Long id,
            @RequestBody Sala salaAtualizada) {

        // ID não existe
        if (!idsExistentes.contains(id)) {
            return ResponseEntity.notFound().build();
        }

        // Preço inválido
        if (salaAtualizada.getPreco() == null ||
                salaAtualizada.getPreco() <= 0) {

            return ResponseEntity.badRequest().build();
        }

        // Nome não informado
        if (salaAtualizada.getNome() == null ||
                salaAtualizada.getNome().isBlank()) {

            return ResponseEntity.badRequest().build();
        }

        for (Sala sala : salas) {

            if (sala.getId().equals(id) &&
                    sala.getDataExclusao() == null) {

                sala.setNome(salaAtualizada.getNome());
                sala.setPreco(salaAtualizada.getPreco());

                return ResponseEntity.ok(sala);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // e) Exclusão lógica por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        // ID não existe
        if (!idsExistentes.contains(id)) {
            return ResponseEntity.notFound().build();
        }

        for (Sala sala : salas) {

            if (sala.getId().equals(id)) {

                // Exclusão lógica
                sala.setDataExclusao(LocalDate.now());

                return ResponseEntity.ok().build();
            }
        }

        return ResponseEntity.notFound().build();
    }
}

