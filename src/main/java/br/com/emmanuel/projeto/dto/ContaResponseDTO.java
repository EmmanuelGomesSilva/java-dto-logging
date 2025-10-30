package br.com.emmanuel.projeto.dto;

import br.com.emmanuel.projeto.enums.StatusContaEnum;
import br.com.emmanuel.projeto.enums.TipoContaEnum;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ContaResponseDTO {

    private Long id;
    private String numeroConta;
    private String agencia;
    private BigDecimal saldo = BigDecimal.ZERO;
    private TipoContaEnum tipoConta;
    private StatusContaEnum statusConta;
    private LocalDate dataAbertura = LocalDate.now();

}
