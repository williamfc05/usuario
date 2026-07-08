package com.javanauta.usuario.business.dto;


import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TelefoneDTO {


    private Long id;
    private String numero;
    private String ddd;


}
