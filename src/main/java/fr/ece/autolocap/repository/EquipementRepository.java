
package fr.ece.autolocap.repository;

import fr.ece.autolocap.Domain.Equipement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipementRepository extends JpaRepository<Equipement, Long> {
}
