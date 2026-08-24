package br.com.etechoracio.ingressos.controller;

import br.com.etechoracio.ingressos.entity.Filme;
import br.com.etechoracio.ingressos.entity.Sala;
import br.com.etechoracio.ingressos.enums.ClassificacaoIndicativaEnum;
import br.com.etechoracio.ingressos.enums.SimNaoEnum;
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
    @GetMapping
    public List<Sala> listarSalas(){
        Sala sala1 = Sala.builder()
                .id(1L)
                .nome("Sala 5 - 2D")
                .preco(15.00)
                .dataExclusao(LocalDateTime.now())
                .build();
        Sala sala2 = Sala.builder()
                .id(2L)
                .nome("Sala 3 - 3D")
                .preco(25.00)
                .dataExclusao(LocalDateTime.now())
                .build();
        Sala sala3 = Sala.builder()
                .id(3L)
                .nome("Sala 7 - 2D")
                .preco(15.00)
                .dataExclusao(LocalDateTime.now())
                .build();
        Sala sala4 = Sala.builder()
                .id(4L)
                .nome("Sala 2 - 3D")
                .preco(25.00)
                .dataExclusao(LocalDateTime.now())
                .build();
        Sala sala5 = Sala.builder()
                .id(5L)
                .nome("Sala 1 - 3D")
                .preco(25.00)
                .dataExclusao(LocalDateTime.now())
                .build();
        return List.of(sala1, sala2, sala3,sala4, sala5);
    }

    private List<Long> idsExistentes = new ArrayList<>(List.of(1L, 2L, 3L, 4L, 5L));

    private Long gerarIdAleatorio() {
        return new Random().nextLong(5) + 1;
    }


    // Implementação do seu código
    @GetMapping("/{id}")
    public ResponseEntity<Sala> buscarPorId(@PathVariable Long id){
        if(idsExistentes.contains(id)) {
            Sala sala1 = Sala.builder()
                    .id(gerarIdAleatorio())
                    .nome("Sala 5 - 2D")
                    .preco(15.00)
                    .dataExclusao(LocalDateTime.now())
                    .build();
            return ResponseEntity.ok(sala1);
        }
        if(idsExistentes.contains(id)) {
            Sala sala2 = Sala.builder()
                    .id(gerarIdAleatorio())
                    .nome("Sala 3 - 3D")
                    .preco(25.00)
                    .dataExclusao(LocalDateTime.now())
                    .build();
            return ResponseEntity.ok(sala2);
        }
        if(idsExistentes.contains(id)) {
            Sala sala3 = Sala.builder()
                    .id(gerarIdAleatorio())
                    .nome("Sala 7 - 2D")
                    .preco(15.00)
                    .dataExclusao(LocalDateTime.now())
                    .build();
            return ResponseEntity.ok(sala3);
        }
        if(idsExistentes.contains(id)) {
            Sala sala4 = Sala.builder()
                    .id(gerarIdAleatorio())
                    .nome("Sala 2 - 3D")
                    .preco(25.00)
                    .dataExclusao(LocalDateTime.now())
                    .build();
            return ResponseEntity.ok(sala4);
        }
        if(idsExistentes.contains(id)) {
            Sala sala5 = Sala.builder()
                    .id(gerarIdAleatorio())
                    .nome("Sala 1 - 3D")
                    .preco(25.00)
                    .dataExclusao(LocalDateTime.now())
                    .build();
            return ResponseEntity.ok(sala5);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Sala> cadastrar(@RequestBody Sala sala, @PathVariable double preco, @PathVariable String nome){
        sala.setId(gerarIdAleatorio());
        return ResponseEntity.status(HttpStatus.CREATED).body(sala);
        if(sala.getPreco()<=0){
            return ResponseEntity.badRequest().build();
        }
        if(sala.getNome() == null){
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sala> atualizar(@RequestBody Sala sala, @PathVariable Long id, @PathVariable double preco, @PathVariable String nome){
        if(idsExistentes.contains(id)) {
            return ResponseEntity.ok(sala);
        }
        if(preco<=0){
            return ResponseEntity.badRequest().build();
        }
        if(nome == null){
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        if(idsExistentes.contains(id)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
