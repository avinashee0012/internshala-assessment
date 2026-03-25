package com.avinashee0012.internshala_assignment.config;

import com.avinashee0012.internshala_assignment.entity.User;
import com.avinashee0012.internshala_assignment.entity.Car;
import com.avinashee0012.internshala_assignment.entity.Rental;
import com.avinashee0012.internshala_assignment.entity.enums.Role;
import com.avinashee0012.internshala_assignment.repository.UserRepo;
import com.avinashee0012.internshala_assignment.repository.CarRepo;
import com.avinashee0012.internshala_assignment.repository.RentalRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.LocalDate;
import java.util.*;

@Configuration
public class DataInitializer {

	@Bean
	public CommandLineRunner initData(UserRepo userRepo, CarRepo carRepo, RentalRepo rentalRepo, PasswordEncoder passwordEncoder) {
		return args -> {
			if (userRepo.count() > 0 || carRepo.count() > 0 || rentalRepo.count() > 0) return;

			List<User> users = new ArrayList<>();
			users.add(new User("Alice Customer", "alice@example.com", passwordEncoder.encode("password1"), Role.CUSTOMER));
			users.add(new User("Bob Customer", "bob@example.com", passwordEncoder.encode("password2"), Role.CUSTOMER));
			users.add(new User("Charlie Customer", "charlie@example.com", passwordEncoder.encode("password3"), Role.CUSTOMER));
			users.add(new User("Diana Agency", "diana.agency@example.com", passwordEncoder.encode("password4"), Role.AGENCY));
			users.add(new User("Eve Agency", "eve.agency@example.com", passwordEncoder.encode("password5"), Role.AGENCY));
			users.add(new User("Frank Agency", "frank.agency@example.com", passwordEncoder.encode("password6"), Role.AGENCY));
			users.add(new User("Grace Agency", "grace.agency@example.com", passwordEncoder.encode("password7"), Role.AGENCY));
			userRepo.saveAll(users);

			Map<String, Long> userEmailToId = new HashMap<>();
			userRepo.findAll().forEach(u -> userEmailToId.put(u.getEmail(), u.getId()));

			List<Car> cars = new ArrayList<>();
			String[] models = {"Toyota Innova", "Honda City", "Hyundai Creta", "Maruti Swift", "Ford EcoSport", "Tata Nexon", "Renault Duster", "Kia Seltos", "Volkswagen Polo", "Skoda Rapid", "Mahindra XUV300", "Nissan Magnite", "MG Hector", "Jeep Compass", "Toyota Fortuner", "Honda Amaze", "Hyundai Venue", "Maruti Baleno", "Ford Figo", "Tata Harrier", "Toyota Glanza", "Honda Jazz", "Hyundai i20", "Maruti Ciaz", "Ford Aspire", "Tata Altroz", "Renault Kwid", "Kia Sonet", "Volkswagen Vento", "Skoda Superb", "Mahindra Scorpio"};
			int[] seats = {7,5,5,5,5,5,5,5,5,5,5,5,5,5,7,5,5,5,5,5,5,5,5,5,5,5,5,5,5,7};
			double[] rents = {2500,1800,2200,1500,2000,2100,1950,2300,1600,1750,2150,1700,2400,2600,3500,1550,1850,1450,1400,2700,1500,1600,1700,1800,1550,1650,1200,1750,1850,2800};
			String[] agencies = {"diana.agency@example.com","eve.agency@example.com","frank.agency@example.com","grace.agency@example.com"};
			for (int i = 0; i < 30; i++) {
				String reg = String.format("MH%02dAB%04d", 12 + (i % 4), 1000 + i);
				Long agencyId = userEmailToId.get(agencies[i % agencies.length]);
				cars.add(new Car(agencyId, models[i], reg, seats[i], rents[i]));
			}
			carRepo.saveAll(cars);

			List<Car> savedCars = carRepo.findAll();
			List<Long> carIds = new ArrayList<>();
			for (Car c : savedCars) carIds.add(c.getId());

			List<Rental> rentals = new ArrayList<>();
			rentals.add(new Rental(userEmailToId.get("alice@example.com"), carIds.get(0), LocalDate.now().minusDays(10), 3));
			rentals.add(new Rental(userEmailToId.get("bob@example.com"), carIds.get(1), LocalDate.now().minusDays(5), 2));
			rentals.add(new Rental(userEmailToId.get("charlie@example.com"), carIds.get(2), LocalDate.now().minusDays(2), 4));
			rentals.add(new Rental(userEmailToId.get("alice@example.com"), carIds.get(3), LocalDate.now().minusDays(1), 1));
			rentals.add(new Rental(userEmailToId.get("bob@example.com"), carIds.get(4), LocalDate.now(), 2));
			rentalRepo.saveAll(rentals);
		};
	}
}
