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
    public List<Sala> listar(){
        Sala sala1 = Sala.builder()
                .id(gerarIdAleatorio())
                .nome("Sala A")
                .preco(25.00)
                .dataExclusao(LocalDateTime.parse("2026-08-25 08:32:10"))
                .build();
        Sala sala2 = Sala.builder()
                .id(gerarIdAleatorio())
                .nome("Sala B")
                .preco(20.00)
                .dataExclusao(LocalDateTime.parse("2026-09-26 08:32:10"))
                .build();
        Sala sala3 = Sala.builder()
                .id(gerarIdAleatorio())
                .nome("Sala C")
                .preco(15.00)
                .dataExclusao(LocalDateTime.parse("2026-10-27 08:32:10"))
                .build();
        return List.of(sala1, sala2, sala3);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sala> buscarPorId(@PathVariable Long id){
        if(idsExistentes.contains(id)){
            Sala sala1 = Sala.builder()
                    .id(id)
                    .nome("Sala A")
                    .preco(25.00)
                    .dataExclusao(LocalDateTime.parse("2026-08-24 08:32:10"))
                    .build();
            return ResponseEntity.ok(sala1);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Sala> cadastrar(@RequestBody Sala sala){
        if(sala.getNome() == null) {
            return ResponseEntity.badRequest().build();
        }
        else if (sala.getPreco() <= 0) {
            return ResponseEntity.badRequest().build();
        }
        else {
            sala.setId(gerarIdAleatorio());
            return ResponseEntity.status(HttpStatus.CREATED).body(sala);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sala> atualizar(@RequestBody Sala sala, @PathVariable Long id){
        if(idsExistentes.contains(id)){
            return ResponseEntity.ok(sala);
        }
        else if(sala.getPreco() <= 0) {
            return ResponseEntity.badRequest().build();
        }
        if(sala.getNome() == null) {
            return ResponseEntity.badRequest().build();
        }
        else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Sala> deletar(@PathVariable Long id){
        if(idsExistentes.contains(id)){
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
