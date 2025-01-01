package ma.souhail.bektachi.billingservice.web;


import ma.souhail.bektachi.billingservice.entities.Bill;
import ma.souhail.bektachi.billingservice.entities.ProductItem;
import ma.souhail.bektachi.billingservice.feing.CustomerRestClient;
import ma.souhail.bektachi.billingservice.feing.ProductRestClient;
import ma.souhail.bektachi.billingservice.repository.BillRepository;
import ma.souhail.bektachi.billingservice.repository.ProductItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BillRestController {
    @Autowired
    private BillRepository billRepository;
    @Autowired
    private ProductItemRepository productItemRepository;
    @Autowired
    private CustomerRestClient customerRestClient;
    @Autowired
    private ProductRestClient productRestClient;

    @GetMapping(path = "/bills/{id}")
    public Bill getBill(@PathVariable Long id) {
        Bill bill = billRepository.findById(id).get();
        bill.setCustomer(customerRestClient.getCustomerById(bill.getCustomerId()));
        bill.getProductItems().forEach(productItem -> {
            productItem.setProduct(productRestClient.getProductById(productItem.getProductId()));
        });
        return bill;
    }
}

