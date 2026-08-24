package br.com.etechoracio.ingressos.controller;

import br.com.etechoracio.ingressos.entity.Sala;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    public List<Sala> listar(){
        Sala sala1 = Sala.builder()
                .id(gerarIdAleatorio())
                .nome("Sala A")
                .capacidade(100)
                .build();
        Sala sala2 = Sala.builder()
                .id(gerarIdAleatorio())
                .nome("Sala B")
                .capacidade(150)
                .build();
        Sala sala3 = Sala.builder()
                .id(gerarIdAleatorio())
                .nome("Sala C")
                .capacidade(125)
                .build();
        return List.of(sala1, sala2, sala3);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sala> buscarPorId(@PathVariable Long id){
        if(idsExistentes.contains(id)){
            Sala sala1 = Sala.builder()
                    .id(id)
                    .nome("Sala A")
                    .capacidade(100)
                    .build();
            return ResponseEntity.ok(sala1);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Sala> cadastrar(@RequestBody Sala sala){
        sala.setId(gerarIdAleatorio());
        return ResponseEntity.status(HttpStatus.CREATED).body(sala);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sala> atualizar(@RequestBody Sala sala, @PathVariable Long id){
        if(idsExistentes.contains(id)){
            return ResponseEntity.ok(sala);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Sala> deletar(@PathVariable Long id){
        if(idsExistentes.contains(id)){
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
