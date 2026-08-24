package br.com.etechoracio.ingressos.controller;

import br.com.etechoracio.ingressos.model.Sala;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/salas")
public class SalaController {

    private List<Long> idsExistentes =
            new ArrayList<>(List.of(gerarIdAleatorio()));

    private List<br.com.etechoracio.ingressos.model.Sala> salas = new ArrayList<>();

    private Long gerarIdAleatorio() {

        Long id;

        do {
            id = new Random().nextLong(100) + 1;
        } while (idsExistentes.contains(id));

        return id;
    }


    @PostMapping
    public ResponseEntity<br.com.etechoracio.ingressos.model.Sala> inserir(@RequestBody br.com.etechoracio.ingressos.model.Sala sala) {


        if (sala.getPreco() == null || sala.getPreco() <= 0) {
            return ResponseEntity.badRequest().build();
        }


        if (sala.getNome() == null || sala.getNome().isBlank()) {
            return ResponseEntity.badRequest().build();
        }


        Long id = gerarIdAleatorio();

        sala.setId(id);
        idsExistentes.add(id);
        salas.add(sala);

        return ResponseEntity.status(HttpStatus.CREATED).body(sala);
    }


    @GetMapping
    public ResponseEntity<List<br.com.etechoracio.ingressos.model.Sala>> listar() {

        return ResponseEntity.ok(salas);
    }


    @GetMapping("/{id}")
    public ResponseEntity<br.com.etechoracio.ingressos.model.Sala> buscarPorId(@PathVariable Long id) {

        if (!idsExistentes.contains(id)) {
            return ResponseEntity.notFound().build();
        }

        for (br.com.etechoracio.ingressos.model.Sala sala : salas) {

            if (sala.getId().equals(id) &&
                    sala.getDataExclusao() == null) {

                return ResponseEntity.ok(sala);
            }
        }

        return ResponseEntity.notFound().build();
    }


    @PutMapping("/{id}")
    public ResponseEntity<br.com.etechoracio.ingressos.model.Sala> atualizar(
            @PathVariable Long id,
            @RequestBody br.com.etechoracio.ingressos.model.Sala salaAtualizada) {


        if (!idsExistentes.contains(id)) {
            return ResponseEntity.notFound().build();
        }


        if (salaAtualizada.getPreco() == null ||
                salaAtualizada.getPreco() <= 0) {

            return ResponseEntity.badRequest().build();
        }


        if (salaAtualizada.getNome() == null ||
                salaAtualizada.getNome().isBlank()) {

            return ResponseEntity.badRequest().build();
        }

        for (br.com.etechoracio.ingressos.model.Sala sala : salas) {

            if (sala.getId().equals(id) &&
                    sala.getDataExclusao() == null) {

                sala.setNome(salaAtualizada.getNome());
                sala.setPreco(salaAtualizada.getPreco());

                return ResponseEntity.ok(sala);
            }
        }

        return ResponseEntity.notFound().build();
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {


        if (!idsExistentes.contains(id)) {
            return ResponseEntity.notFound().build();
        }

        for (br.com.etechoracio.ingressos.model.Sala sala : salas) {

            if (sala.getId().equals(id)) {


                sala.setDataExclusao(LocalDate.now());

                return ResponseEntity.ok().build();
            }
        }

        return ResponseEntity.notFound().build();
    }
}