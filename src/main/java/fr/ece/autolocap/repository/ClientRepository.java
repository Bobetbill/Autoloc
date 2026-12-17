
package fr.ece.autolocap.repository;

import fr.ece.autolocap.Domain.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
