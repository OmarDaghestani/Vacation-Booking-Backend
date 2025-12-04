package com.example.vacationbookingbackend;

import com.example.vacationbookingbackend.dao.CountryRepository;
import com.example.vacationbookingbackend.dao.CustomerRepository;
import com.example.vacationbookingbackend.dao.DivisionRepository;
import com.example.vacationbookingbackend.entities.Country;
import com.example.vacationbookingbackend.entities.Customer;
import com.example.vacationbookingbackend.entities.Division;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class VacationBookingBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(VacationBookingBackendApplication.class, args);
	}

	@Bean
	public CommandLineRunner loadData(CustomerRepository customerRepository, DivisionRepository divisionRepository, CountryRepository countryRepository) {
		return (args) -> {

			Country country = new Country();
			country.setCountryName("Sample Country");
			countryRepository.save(country);

			// Create and save a sample division and associate it with the country
			Division division = new Division();
			division.setDivision("Sample Division");
			division.setCountry(country);  // Associate the country with the division
			divisionRepository.save(division);

			// Create and save sample customers
			Customer customer1 = new Customer();
			customer1.setCustomerFirstName("Marry");
			customer1.setCustomerLastName("Ann");
			customer1.setAddress("123 Main St");
			customer1.setPostalCode("12345");
			customer1.setPhone("555-1234");
			customer1.setDivision(division);
			customer1.setCreateDate(new Date());
			customer1.setLastUpdate(new Date());

			Customer customer2 = new Customer();
			customer2.setCustomerFirstName("Jane");
			customer2.setCustomerLastName("Smith");
			customer2.setAddress("456 Oak St");
			customer2.setPostalCode("54321");
			customer2.setPhone("555-5678");
			customer2.setDivision(division);
			customer2.setCreateDate(new Date());
			customer2.setLastUpdate(new Date());

			Customer customer3 = new Customer();
			customer3.setCustomerFirstName("Alice");
			customer3.setCustomerLastName("Johnson");
			customer3.setAddress("789 Pine St");
			customer3.setPostalCode("67890");
			customer3.setPhone("555-9876");
			customer3.setDivision(division);
			customer3.setCreateDate(new Date());
			customer3.setLastUpdate(new Date());

			Customer customer4 = new Customer();
			customer4.setCustomerFirstName("Bob");
			customer4.setCustomerLastName("Williams");
			customer4.setAddress("321 Elm St");
			customer4.setPostalCode("87654");
			customer4.setPhone("555-4321");
			customer4.setDivision(division);
			customer4.setCreateDate(new Date());
			customer4.setLastUpdate(new Date());

			Customer customer5 = new Customer();
			customer5.setCustomerFirstName("Charlie");
			customer5.setCustomerLastName("Brown");
			customer5.setAddress("654 Maple St");
			customer5.setPostalCode("98765");
			customer5.setPhone("555-6789");
			customer5.setDivision(division);
			customer5.setCreateDate(new Date());
			customer5.setLastUpdate(new Date());

			// Save all customers
			customerRepository.save(customer1);
			customerRepository.save(customer2);
			customerRepository.save(customer3);
			customerRepository.save(customer4);
			customerRepository.save(customer5);
		};
	}
}
