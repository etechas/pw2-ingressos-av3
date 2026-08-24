package br.com.etechoracio.ingressos.controller;

import br.com.etechoracio.ingressos.entity.Filme;
import br.com.etechoracio.ingressos.entity.Sala;
import br.com.etechoracio.ingressos.enums.ClassificacaoIndicativaEnum;
import br.com.etechoracio.ingressos.enums.SimNaoEnum;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class SalaController {

    private List<Long> idsExistentes = new ArrayList<>(List.of(1L, 2L, 3L, 4L, 5L));

    private Long gerarIdAleatorio() {
        return new Random().nextLong(5) + 1;
    }

    // Implementação do seu código

    @PostMapping
    public ResponseEntity<Sala> cadastrar(@RequestBody Sala sala){
        sala.setId(100L);
        if (sala.getPreço() <=0 && sala.getPreço() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(sala);
        }
        if (sala.getNome() != null && sala.getNome().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(sala);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(sala);
    }
    @GetMapping
    public List<Sala> listar(){
        Sala sala1 = Sala.builder()
                .id(1L)
                .nome("Sala do Homem-Aranha: De Volta ao Lar")
                .preço(67.67)
                .build();
        Sala sala2 = Sala.builder()
                .id(2L)
                .nome("Sala do Homem-Aranha: Longe de Casa")
                .preço(67.67)
                .build();
        Sala sala3 = Sala.builder()
                .id(3L)
                .nome("Sala do Homem-Aranha: Sem Volta pra Casa")
                .preço(67.67)
                .build();
        Sala sala4 = Sala.builder()
                .id(4L)
                .nome("Sala do Homem-Aranha: Sem Casa")
                .preço(67.67)
                .build();
        Sala sala5 = Sala.builder()
                .id(5L)
                .nome("Sala do Homem-Aranha: Minha Casa, Minha Vida")
                .preço(67.67)
                .build();
        return List.of(sala1, sala2, sala3, sala4, sala5);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Sala> buscarPorId(@PathVariable Long id){
        if(idsExistentes.contains(id)) {
            Sala sala5 = Sala.builder()
                    .id(5L)
                    .nome("Sala do Homem-Aranha: Minha Casa, Minha Vida")
                    .preço(67.67)
                    .build();
            return ResponseEntity.ok(sala5);
        }
        return ResponseEntity.notFound().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<Sala> atualizar(@RequestBody Sala sala,
                                           @PathVariable Long id){
        if(idsExistentes.contains(id)) {
            return ResponseEntity.ok(sala);
        }
        if (sala.getPreço() <=0 && sala.getPreço() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(sala);
        }
        if (sala.getNome() != null && sala.getNome().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(sala);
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
