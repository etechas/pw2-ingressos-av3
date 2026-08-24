package br.com.etechoracio.ingressos.entity;

import lombok.*;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@AllArgsConstructor
public class Sala {
    private Long id;
    private String nome;
    private double preco;
    private LocalDateTime dataExclusao;
}

