
package fr.ece.autolocap.repository;

import fr.ece.autolocap.Domain.Contrat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContratRepository extends JpaRepository<Contrat, Long> {
}
