package br.com.etechoracio.ingressos.entity;

import lombok.*;

import java.time.LocalDateTime;
@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Sala {
    private Long id;
    private String nome;
    private Double preco;
    private LocalDateTime dataExclusao;
}
