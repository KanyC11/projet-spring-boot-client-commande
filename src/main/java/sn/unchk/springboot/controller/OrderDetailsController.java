package sn.unchk.springboot.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import sn.unchk.springboot.DTO.OrderDetailsDTO;
import sn.unchk.springboot.entity.OrderDetails;
import sn.unchk.springboot.repository.CommandeRepository;
import sn.unchk.springboot.repository.OrderDetailsRepository;
import sn.unchk.springboot.repository.ProductRepository;
import java.util.List;

@RestController @RequestMapping("/api/v1/order-details") @RequiredArgsConstructor
public class OrderDetailsController {
    private final OrderDetailsRepository repository;
    private final CommandeRepository commandes;
    private final ProductRepository products;
    @PostMapping public OrderDetails create(@Valid @RequestBody OrderDetailsDTO dto) { OrderDetails d = new OrderDetails(); apply(d, dto); return repository.save(d); }
    @GetMapping public List<OrderDetails> all() { return repository.findAll(); }
    @GetMapping("/{id}") public OrderDetails one(@PathVariable Long id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)); }
    @PutMapping("/{id}") public OrderDetails update(@PathVariable Long id, @Valid @RequestBody OrderDetailsDTO dto) { OrderDetails d = one(id); apply(d, dto); return repository.save(d); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) { repository.delete(one(id)); }
    private void apply(OrderDetails d, OrderDetailsDTO dto) {
        d.setCommande(commandes.findById(dto.commandeId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Commande introuvable")));
        d.setProduct(products.findById(dto.productId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit introuvable")));
        d.setPrice(dto.price()); d.setQuantite(dto.quantite());
    }
}
