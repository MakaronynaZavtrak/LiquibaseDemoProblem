package oleg.dev.liquibasedemo.repository;

import oleg.dev.liquibasedemo.entity.ImplantSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImplantSessionRepository extends JpaRepository<ImplantSession, Long> {
}
