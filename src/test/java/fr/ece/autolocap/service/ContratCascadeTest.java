
package fr.ece.autolocap.service;

import fr.ece.autolocap.Domain.Contrat;
import fr.ece.autolocap.Domain.Paiement;
import fr.ece.autolocap.repository.ContratRepository;
import fr.ece.autolocap.repository.PaiementRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ContratCascadeTest {

    @Autowired
    private ContratRepository contratRepository;

    @Autowired
    private PaiementRepository paiementRepository;

    @Test
    void testCascadeDelete() {
        Contrat contrat = new Contrat();
        contrat.setDateSignature(LocalDate.now());
        contrat.setMontantTotal(new BigDecimal("1000"));
        contrat.setValide(true);
        contrat.setPayments(new ArrayList<>());

        Paiement paiement1 = new Paiement();
        paiement1.setMontant(new BigDecimal("500"));
        paiement1.setDatePaiement(LocalDate.now());
        paiement1.setContrat(contrat);

        Paiement paiement2 = new Paiement();
        paiement2.setMontant(new BigDecimal("500"));
        paiement2.setDatePaiement(LocalDate.now());
        paiement2.setContrat(contrat);

        contrat.getPayments().add(paiement1);
        contrat.getPayments().add(paiement2);

        contrat = contratRepository.save(contrat);

        Long contratId = contrat.getIdContrat();

        assertEquals(2, paiementRepository.findAll().size());

        contratRepository.deleteById(contratId);

        assertEquals(0, paiementRepository.findAll().size());
    }
}
