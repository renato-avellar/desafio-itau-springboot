package desafio.itau.springboot.dto;

import java.time.OffsetDateTime;
import java.util.Objects;

public record Transaction(double valor, OffsetDateTime dataHora) {

    public Transaction{
        Objects.requireNonNull(valor, "O valor da transação não pode ser nulo");
        Objects.requireNonNull(dataHora, "A data e hora da transação não podem ser nulas");

    }
}
