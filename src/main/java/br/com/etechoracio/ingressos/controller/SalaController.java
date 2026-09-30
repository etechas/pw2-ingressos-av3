package br.com.etechoracio.ingressos.controller;

import br.com.etechoracio.ingressos.entity.Filme;
import br.com.etechoracio.ingressos.entity.Sala;
import br.com.etechoracio.ingressos.enums.ClassificacaoIndicativaEnum;
import br.com.etechoracio.ingressos.enums.SimNaoEnum;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/sala")
public class SalaController {

    private List<Long> idsExistentes = new ArrayList<>(List.of(1L, 2L, 3L, 4L, 5L));

    private Long gerarIdAleatorio() {
        return new Random().nextLong(5) + 1;
    }

    @PostMapping
    public ResponseEntity<Sala> cadastrar(@RequestBody Sala sala) {
        if (sala.getPreco() > 0.00) {
            return ResponseEntity.status(HttpStatus.CREATED).body(sala);
        }
        if (sala.getNome() == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public List<Sala> listar() {
        Sala sala1 = Sala.builder()
                .idSala(gerarIdAleatorio())
                .preco(2.00)
                .nome("Homem Barata")
                .build();
        Sala sala2 = Sala.builder()
                .idSala(gerarIdAleatorio())
                .preco(10.00)
                .nome("Galo Preto e Branco")
                .build();
        return List.of(sala1, sala2);
    }

    @GetMapping
    public ResponseEntity<Sala> buscarPorId(@PathVariable Long id) {
        if (idsExistentes.contains(id)) {
            Sala sala1 = Sala.builder()
                    .idSala(gerarIdAleatorio())
                    .preco(2.00)
                    .nome("Homem Barata")
                    .build();
            return ResponseEntity.ok(sala1);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sala> atualizar(@RequestBody Sala sala,
                                          @PathVariable Long id) {
        if (idsExistentes.contains(id)) {
            return ResponseEntity.ok(sala);
        }
        if (sala.getPreco() <= 0.00) {
            return ResponseEntity.status(HttpStatus.CREATED).body(sala);
        }
        if (sala.getNome() == null) {
            return ResponseEntity.notFound().build();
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


    // Implementação do seu código


}
