package oleg.dev.liquibasedemo.repository;

import oleg.dev.liquibasedemo.entity.Civilian;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CivilianRepository extends JpaRepository<Civilian, Long> {
}
