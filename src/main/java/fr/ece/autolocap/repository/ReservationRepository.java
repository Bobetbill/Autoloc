
package fr.ece.autolocap.repository;

import fr.ece.autolocap.Domain.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
