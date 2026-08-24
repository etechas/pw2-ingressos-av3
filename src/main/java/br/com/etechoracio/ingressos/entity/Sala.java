package br.com.etechoracio.ingressos.entity;

import lombok.*;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDateTime;


@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Sala {
    private Long id;
    private String Nome;
    private double Preco;
    private LocalDateTime dataDeExclusão;

}
