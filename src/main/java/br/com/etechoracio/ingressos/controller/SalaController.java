package br.com.etechoracio.ingressos.controller;

import br.com.etechoracio.ingressos.entity.Filme;
import br.com.etechoracio.ingressos.entity.Sala;
import br.com.etechoracio.ingressos.enums.ClassificacaoIndicativaEnum;
import br.com.etechoracio.ingressos.enums.SimNaoEnum;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/filmes")
public class  SalaController {
    @GetMapping
    public List<Sala> listar() {
        Sala sala1 = Sala.builder()
                .id(gerarIdAleatorio())
                .nome("1")
                .preco(25.90)
                .data_de_exclusao(LocalDate.of(2026,04,25))
                .build();

        Sala sala2 = Sala.builder()
                .id(gerarIdAleatorio())
                .nome("2")
                .preco(25.00)
                .data_de_exclusao(LocalDate.of(2026,06,26))
                .build();

        Sala sala3 = Sala.builder()
                .id(gerarIdAleatorio())
                .nome("3")
                .preco(35.90)
                .data_de_exclusao(LocalDate.of(2027,07,12))
                .build();

        Sala sala4 = Sala.builder()
                .id(gerarIdAleatorio())
                .nome("4")
                .preco(67.90)
                .data_de_exclusao(LocalDate.of(2026,02,17))
                .build();

        Sala sala5 = Sala.builder()
                .id(gerarIdAleatorio())
                .nome("5")
                .preco(44.90)
                .data_de_exclusao(LocalDate.of(2027,01,10))
                .build();

        return List.of(sala1, sala2, sala3, sala4, sala5);
    }

    private List<Long> idsExistentes = new ArrayList<>(List.of(1L, 2L, 3L, 4L, 5L));
    @GetMapping("/{id}")
    private ResponseEntity<Sala> acharPorId(@PathVariable Long id){
        if(idsExistentes.contains(id)) {
            Sala sala1 = Sala.builder()
                    .id(id)
                    .nome("1")
                    .preco(25.90)
                    .data_de_exclusao(LocalDate.of(2026,04,25))
                    .build();

            return ResponseEntity.ok(sala1);
        }
        return ResponseEntity.notFound().build();
    }
    @PostMapping
    public ResponseEntity<Sala> cadastrar(@RequestBody Sala sala){
        sala.setId(100L);
        return ResponseEntity.status(HttpStatus.CREATED).body(sala);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Sala> atualizar(@RequestBody Sala sala,
                                           @PathVariable Long id){
        if(idsExistentes.contains(id)) {
            return ResponseEntity.ok(sala);
        }
        return ResponseEntity.notFound().build();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        if(idsExistentes.contains(id)) {
            Sala salaExclusao = Sala.builder()
                    .id(id)
                    .data_de_exclusao(LocalDate.of(2026,04,25))
                    .build();
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    private Long gerarIdAleatorio() {
        return new Random().nextLong(5) + 1;
    }

    // Implementação do seu código




}
