package fr.ece.autolocap.repository;

import fr.ece.autolocap.Domain.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {
}
