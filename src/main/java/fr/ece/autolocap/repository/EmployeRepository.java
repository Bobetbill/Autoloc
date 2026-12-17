
package fr.ece.autolocap.repository;

import fr.ece.autolocap.Domain.Employe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeRepository extends JpaRepository<Employe, Long> {
}
