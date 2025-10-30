package br.com.emmanuel.projeto.dto;

import br.com.emmanuel.projeto.entity.Cliente;
import br.com.emmanuel.projeto.enums.StatusContaEnum;
import br.com.emmanuel.projeto.enums.TipoContaEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ContaRequestDTO {

    @NotNull(message = "O ID do cliente é obrigatório")
    private Long clienteId;

    @NotBlank(message = "Número da conta é obrigatório.")
    private String numeroConta;

    @NotBlank(message = "Agência é obrigatório.")
    private String agencia;

    private BigDecimal saldo = BigDecimal.ZERO;

    @NotNull(message = "Tipo de conta é obrigatório")
    private TipoContaEnum tipoConta;

    private StatusContaEnum statusConta = StatusContaEnum.ATIVA;

    private LocalDate dataAbertura = LocalDate.now();

}
