package br.com.etechoracio.ingressos.controller;

import br.com.etechoracio.ingressos.entity.Filme;
import br.com.etechoracio.ingressos.entity.Sala;
import br.com.etechoracio.ingressos.enums.ClassificacaoIndicativaEnum;
import br.com.etechoracio.ingressos.enums.SimNaoEnum;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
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

    // Implementação do seu código
    @GetMapping
    public List<Sala> listar(){
        Sala sala1 = Sala.builder().id(1L).nome("Sala 1").preco(30.00).dataDeExclusao(LocalDate.now()).build();
        Sala sala2 = Sala.builder().id(2L).nome("Sala 2").preco(20.00).dataDeExclusao(LocalDate.now()).build();
        Sala sala3 = Sala.builder().id(3L).nome("Sala 3").preco(10.00).dataDeExclusao(LocalDate.now()).build();
        Sala sala4 = Sala.builder().id(4L).nome("Sala 4").preco(40.00).dataDeExclusao(LocalDate.now()).build();
        Sala sala5 = Sala.builder().id(5L).nome("Sala 5").preco(50.00).dataDeExclusao(LocalDate.now()).build();
        return List.of(sala1, sala2, sala3, sala4, sala5);
    }
    @PostMapping
    public ResponseEntity<Sala> cadastrar(@RequestBody Sala sala){
        if(preco > 0 && nome != null){
            return ResponseEntity.ok(sala);
        } else{
            return ResponseEntity.badRequest().body(sala);
        }
    }
    @GetMapping("/{id}")
    public ResponseEntity<Sala> buscarPorId(@PathVariable Long id){
        if(idsExistentes.contains(id) && preco > 0 && nome != null) {
            Sala sala1 = Sala.builder().id(1L).nome("Sala 1").preco(30.00).dataDeExclusao(LocalDate.now()).build();
            return ResponseEntity.ok(sala1);
        }
        return ResponseEntity.notFound().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<Sala> atualizar(@RequestBody Sala sala,
                                           @PathVariable Long id){
        if(idsExistentes.contains(id) && preco > 0 && nome != null) {
            return ResponseEntity.ok(sala);
        }
        return ResponseEntity.badRequest().build();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        if(idsExistentes.contains(id)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }








}
