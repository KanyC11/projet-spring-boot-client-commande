package sn.unchk.springboot.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import sn.unchk.springboot.DTO.CreateClientDTO;
import sn.unchk.springboot.entity.Client;
import sn.unchk.springboot.repository.ClientRepository;
import java.util.List;

@RestController
@RequestMapping("/api/v1/clients")
@RequiredArgsConstructor
public class ClientController {
    private final ClientRepository repository;
    @PostMapping public Client create(@Valid @RequestBody CreateClientDTO dto) {
        Client c = new Client(); c.setFirstname(dto.firstname()); c.setLastname(dto.lastname()); c.setEmail(dto.email()); return repository.save(c);
    }
    @GetMapping public List<Client> all() { return repository.findAll(); }
    @GetMapping("/{id}") public Client one(@PathVariable Long id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)); }
    @PutMapping("/{id}") public Client update(@PathVariable Long id, @Valid @RequestBody CreateClientDTO dto) {
        Client c = one(id); c.setFirstname(dto.firstname()); c.setLastname(dto.lastname()); c.setEmail(dto.email()); return repository.save(c);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) { repository.delete(one(id)); }
}
