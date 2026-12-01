package sn.unchk.springboot.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import sn.unchk.springboot.DTO.ProductDTO;
import sn.unchk.springboot.entity.Product;
import sn.unchk.springboot.repository.ProductRepository;
import java.util.List;

@RestController @RequestMapping("/api/v1/products") @RequiredArgsConstructor
public class ProductController {
    private final ProductRepository repository;
    @PostMapping public Product create(@Valid @RequestBody ProductDTO dto) { Product p = new Product(); p.setName(dto.name()); p.setPrice(dto.price()); return repository.save(p); }
    @GetMapping public List<Product> all() { return repository.findAll(); }
    @GetMapping("/{id}") public Product one(@PathVariable Long id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)); }
    @PutMapping("/{id}") public Product update(@PathVariable Long id, @Valid @RequestBody ProductDTO dto) { Product p = one(id); p.setName(dto.name()); p.setPrice(dto.price()); return repository.save(p); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) { repository.delete(one(id)); }
}
