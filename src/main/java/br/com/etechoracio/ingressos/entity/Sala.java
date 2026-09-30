package br.com.etechoracio.ingressos.entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class Sala {
    private Long id;
    private String nome;
    private double preco;
    private LocalDateTime data_Exclusao;
}
