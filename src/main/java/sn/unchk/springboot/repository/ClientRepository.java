package sn.unchk.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.springboot.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {


}
