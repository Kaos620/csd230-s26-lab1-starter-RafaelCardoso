package csd230.s26.lab1.repositories;

import csd230.s26.lab1.entities.DigitalGameEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DigitalGameRepository extends JpaRepository<DigitalGameEntity, Long> {
}
