package br.com.etechoracio.ingressos.controller;

import br.com.etechoracio.ingressos.entity.Filme;
import br.com.etechoracio.ingressos.entity.Sala;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@RestController

public class SalaController {

    private List<Long> idsExistentes = new ArrayList<>(List.of(1L, 2L, 3L, 4L, 5L));

    private Long gerarIdAleatorio() {
        return new Random().nextLong(5) + 1;
    }

    // Implementação do seu código
    //A
@PostMapping
    public ResponseEntity<Sala> InserirSala(@RequestBody Sala sala) {
        if (sala.getNome() != null && sala.getNome().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        if (sala.getPreco() <=0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        sala.setId(gerarIdAleatorio());
        return ResponseEntity.status(HttpStatus.CREATED).body(sala);
    }

    //B
    @GetMapping
    public List<Sala> listarSalas(){
        Sala sala1 = Sala.builder()
                .id(1L)
                .nome("Sala Legal")
                .preco(35.0)
                .build();
        Sala sala2 = Sala.builder()
                .id(2L)
                .nome("Sala 3D")
                .preco(40.0)
                .build();
        Sala sala3 = Sala.builder()
                .id(3L)
                .nome("Sala Executiva")
                .preco(100.0)
                .build();
        Sala sala4 = Sala.builder()
                .id(4L)
                .nome("Sala da Plebe")
                .preco(10.59)
                .build();
        Sala sala5 = Sala.builder()
                .id(5L)
                .nome("Sala do Farm")
                .preco(78.89)
                .build();
        return List.of(sala1, sala2, sala3, sala4, sala5);
    }

    //C
    @GetMapping("{/id}")
    public ResponseEntity<Sala> buscarPorId(@PathVariable Long id){
        if (idsExistentes.contains(id)){
            Sala sala = Sala.builder()
                    .id(id)
                    .nome("Sala Padrâo")
                    .preco(20.0)
                    .build();
            return ResponseEntity.ok(sala);
        }
        return ResponseEntity.notFound().build();
    }

    //D
    @PutMapping("/{id}")
    public ResponseEntity<Sala> atualizarSala(@PathVariable Long id, @RequestBody Sala sala){
        if (idsExistentes.contains(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        if (sala.getNome() != null && sala.getNome().isEmpty()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        if (sala.getPreco() <= 0){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        sala.setId(id);
        return ResponseEntity.ok(sala);
    }

    //E
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delSala (@PathVariable Long id){
        if (idsExistentes.contains(id)){
            Sala salaExcluida = Sala.builder()
                    .id(id)
                    .dataDeExclusao(LocalDate.now())
                    .build();
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}




