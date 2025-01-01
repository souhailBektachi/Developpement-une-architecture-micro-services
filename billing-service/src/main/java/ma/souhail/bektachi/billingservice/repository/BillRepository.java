package ma.souhail.bektachi.billingservice.repository;

import ma.souhail.bektachi.billingservice.entities.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRepository extends JpaRepository<Bill, Long> {
}

