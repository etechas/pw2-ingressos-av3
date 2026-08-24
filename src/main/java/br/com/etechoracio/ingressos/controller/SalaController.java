package br.com.etechoracio.ingressos.controller;

import br.com.etechoracio.ingressos.entity.Filme;
import br.com.etechoracio.ingressos.entity.Sala;
import br.com.etechoracio.ingressos.enums.ClassificacaoIndicativaEnum;
import br.com.etechoracio.ingressos.enums.SimNaoEnum;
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

    // Implementação do seu código


    @GetMapping
    public List<Sala> listar(){
        Sala sala1 = Sala.builder()
                .id(gerarIdAleatorio())
                .nome("Sala 2")
                .preco(48.0)
                .dataExclusao(LocalDateTime.of(2026, 9, 12, 0, 0))
                .build();
        return List.of(sala1);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sala> buscarPorId(@PathVariable Long id){
        if(idsExistentes.contains(id)) {
            Sala sala1 = Sala.builder()
                    .id(gerarIdAleatorio())
                    .nome("Sala 2")
                    .preco(48.0)
                    .dataExclusao(LocalDateTime.of(2026, 9, 12, 0, 0))
                    .build();
            return ResponseEntity.ok(sala1);
        }
        return ResponseEntity.notFound().build();
}
    @PutMapping("/{id}")
    public ResponseEntity<Sala> atualizar(@RequestBody Sala sala,@PathVariable Long id){
        if (sala.getNome() == null){
            return ResponseEntity.badRequest().build();
        }
        if (sala.getPreco() <= 0){
            return ResponseEntity.badRequest().build();
        }
        if(idsExistentes.contains(id)) {
            return ResponseEntity.ok(sala);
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
