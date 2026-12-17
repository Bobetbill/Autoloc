
package fr.ece.autolocap.repository;

import fr.ece.autolocap.Domain.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaiementRepository extends JpaRepository<Paiement, Long> {
}
