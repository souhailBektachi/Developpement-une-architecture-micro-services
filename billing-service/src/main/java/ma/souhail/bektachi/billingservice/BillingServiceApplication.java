package ma.souhail.bektachi.billingservice;

import ma.souhail.bektachi.billingservice.entities.Bill;
import ma.souhail.bektachi.billingservice.entities.ProductItem;
import ma.souhail.bektachi.billingservice.feing.CustomerRestClient;
import ma.souhail.bektachi.billingservice.feing.ProductRestClient;
import ma.souhail.bektachi.billingservice.model.Customer;
import ma.souhail.bektachi.billingservice.model.Product;
import ma.souhail.bektachi.billingservice.repository.BillRepository;
import ma.souhail.bektachi.billingservice.repository.ProductItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Collection;
import java.util.Date;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

	public static void main(String[] args) {

		SpringApplication.run(BillingServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(BillRepository billRepository,
										ProductItemRepository productItemRepository,
										CustomerRestClient customerRestClient,
										ProductRestClient productRestClient) {
		Collection<Customer> customers = customerRestClient.getAllCustomers().getContent();
		Collection<Product> products = productRestClient.getAllProducts().getContent();

		return args -> {
			customers.forEach(customer -> {
				Bill bill = Bill.builder()
						.billingDate(new Date())
						.customerId(customer.getId())
						.build();
				billRepository.save(bill);
				products.forEach(product -> {
					ProductItem productItem = ProductItem.builder()
							.bill(bill)
							.productId(product.getId())
							.quantity(1+new Random().nextInt(10))
							.unitPrice(product.getPrice())
							.build();
					productItemRepository.save(productItem);
				});
			});
		};
	}
}

