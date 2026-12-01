package sn.unchk.springboot.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
public record CreateClientDTO(@NotNull(message="le prenom est obligatoire") String firstname, String lastname,@Email String email) {
}
