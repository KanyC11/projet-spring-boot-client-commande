package sn.unchk.springboot.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public record ProductDTO(@NotBlank String name, @PositiveOrZero int price) {}
