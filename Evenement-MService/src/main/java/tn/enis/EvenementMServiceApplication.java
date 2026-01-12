package tn.enis;

import java.util.Date;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import lombok.AllArgsConstructor;
import tn.enis.dao.EvenementRepository;
import tn.enis.entities.Evenement;
@AllArgsConstructor
@SpringBootApplication
public class EvenementMServiceApplication implements CommandLineRunner {

	EvenementRepository evRepository;
	RepositoryRestConfiguration configuration;

	public static void main(String[] args) {
		SpringApplication.run(EvenementMServiceApplication.class, args);
	}

	public void run(String... args) throws Exception {
		configuration.exposeIdsFor(Evenement.class);

		// Création des ev
		Evenement ev1 = Evenement.builder()
				.date(new Date())
				.titre("integration")
				.lieu("enis")
				.build();
		evRepository.save(ev1);

	}
}
