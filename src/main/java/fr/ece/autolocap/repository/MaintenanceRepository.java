
package fr.ece.autolocap.repository;

import fr.ece.autolocap.Domain.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {
}
