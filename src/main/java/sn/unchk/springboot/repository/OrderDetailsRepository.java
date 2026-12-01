package sn.unchk.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.springboot.entity.OrderDetails;

public interface OrderDetailsRepository extends JpaRepository<OrderDetails, Long> {}
