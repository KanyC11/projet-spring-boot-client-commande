package sn.unchk.springboot.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record OrderDetailsDTO(@NotNull Long commandeId, @NotNull Long productId,
                              @PositiveOrZero int price, @Positive int quantite) {}
