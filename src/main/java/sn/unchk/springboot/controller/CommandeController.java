package sn.unchk.springboot.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import sn.unchk.springboot.DTO.CommandeDTO;
import sn.unchk.springboot.entity.Commande;
import sn.unchk.springboot.repository.ClientRepository;
import sn.unchk.springboot.repository.CommandeRepository;
import java.time.LocalDateTime;
import java.util.List;

/** Expose les opérations de gestion des commandes. */
@RestController
@RequestMapping("/api/v1/commandes")
@RequiredArgsConstructor
public class CommandeController {
    // Repositories utilisés pour enregistrer les commandes et retrouver leur client.
    private final CommandeRepository repository;
    private final ClientRepository clients;

    /** Crée une commande ; si aucune date n'est fournie, utilise la date et l'heure actuelles. */
    @PostMapping
    public Commande create(@Valid @RequestBody CommandeDTO dto) {
        Commande commande = new Commande();
        commande.setDateCommande(dto.dateCommande() == null ? LocalDateTime.now() : dto.dateCommande());
        // Une commande doit être associée à un client existant.
        commande.setClient(clients.findById(dto.clientId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client introuvable")));
        return repository.save(commande);
    }

    /** Retourne toutes les commandes. */
    @GetMapping
    public List<Commande> all() {
        return repository.findAll();
    }

    /** Retourne une commande ou une erreur HTTP 404 si elle n'existe pas. */
    @GetMapping("/{id}")
    public Commande one(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    /** Modifie la date et le client d'une commande existante. */
    @PutMapping("/{id}")
    public Commande update(@PathVariable Long id, @Valid @RequestBody CommandeDTO dto) {
        Commande commande = one(id);
        // Si la date est absente, on conserve la date déjà enregistrée.
        if (dto.dateCommande() != null) {
            commande.setDateCommande(dto.dateCommande());
        }
        commande.setClient(clients.findById(dto.clientId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client introuvable")));
        return repository.save(commande);
    }

    /** Supprime une commande existante. */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        repository.delete(one(id));
    }
}
