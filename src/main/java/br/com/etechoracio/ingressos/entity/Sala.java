package br.com.etechoracio.ingressos.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Builder
@Setter
@Getter
public class Sala {
    private Long idSala;
    private String nome;
    private double preco;
    private LocalDateTime dataExclusao;

}
