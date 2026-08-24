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
    private List<Sala> salas=new ArrayList<>();
    private List<Long> idsExistentes = new ArrayList<>(List.of(1L, 2L, 3L, 4L, 5L));

    private Long gerarIdAleatorio() {
        return new Random().nextLong(5) + 1;
    }

    // Implementação do seu código

@PostMapping
    public ResponseEntity<?>cadastrar(@RequestBody Sala sala){
        if (sala.getNome() == null||sala.getNome().isBlank()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Nome não Informado");
        }
        if (sala.getPreco() == null || sala.getPreco() <= 0){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Preço Invalido");
        }
        Long novoId = gerarIdAleatorio();
        sala.setId(novoId);
        salas.add(sala);
        idsExistentes.add(novoId);
    return ResponseEntity.status(HttpStatus.CREATED).body(sala);
}
@GetMapping
    public ResponseEntity <List<Sala>>listar(){
        return ResponseEntity.ok(salas);
    }
    @GetMapping("/{id}")
    public ResponseEntity <?> buscarPorId(@PathVariable Long id){
        if(!idsExistentes.contains(id)){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Sala não encontrada");
        }
        Sala salaEncontrada = salas.stream()
                .filter(s ->s.getId().equals(id))
                .findFirst()
                .orElse(null);
        return ResponseEntity.ok(salaEncontrada);

    }
    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody Sala salaAtualizada) {
        if (!idsExistentes.contains(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Sala não encontrada");
        }
        if (salaAtualizada.getNome() == null || salaAtualizada.getNome().isBlank()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Nome não informado");
        }
        if (salaAtualizada.getPreco() == null || salaAtualizada.getPreco() <= 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Preço inválido");

        }
        for (Sala s : salas) {
            if (s.getId().equals(id)) {
                s.setNome(salaAtualizada.getNome());
                s.getPreco();
                s.setPreco(salaAtualizada.getPreco());
                return ResponseEntity.ok(s);
            }

        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> excluir(@PathVariable Long id) {

        if (!idsExistentes.contains(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Sala não encontrada");

        }
        for (Sala s : salas) {

            if (s.getId().equals(id)) {

                s.setDataExclusao(LocalDateTime.now());
                break;
            }
        }
        return ResponseEntity.ok().build();
    }
}
