package sn.unchk.springboot.DTO;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record CommandeDTO(LocalDateTime dateCommande, @NotNull Long clientId) {}
