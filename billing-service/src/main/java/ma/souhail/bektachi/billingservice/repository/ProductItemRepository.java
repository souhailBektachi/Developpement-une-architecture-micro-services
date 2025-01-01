package ma.souhail.bektachi.billingservice.repository;

import ma.souhail.bektachi.billingservice.entities.ProductItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductItemRepository extends JpaRepository<ProductItem, Long> {
}

