package oleg.dev.liquibasedemo.repository;

import oleg.dev.liquibasedemo.entity.Cyberware;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CyberwareRepository extends JpaRepository<Cyberware, Long> {
}
