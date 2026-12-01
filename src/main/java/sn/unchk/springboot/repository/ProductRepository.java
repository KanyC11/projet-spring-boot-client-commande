package sn.unchk.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.springboot.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
