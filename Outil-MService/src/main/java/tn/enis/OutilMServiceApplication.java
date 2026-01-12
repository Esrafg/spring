package tn.enis;

import java.util.Date;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import lombok.AllArgsConstructor;
import tn.enis.dao.OutilRepository;
import tn.enis.entities.Outil;

@AllArgsConstructor
@EnableDiscoveryClient
@SpringBootApplication
public class OutilMServiceApplication implements CommandLineRunner {

	OutilRepository outilRepository;
	RepositoryRestConfiguration configuration;

	public static void main(String[] args) {
		SpringApplication.run(OutilMServiceApplication.class, args);
	}

	public void run(String... args) throws Exception {
		configuration.exposeIdsFor(Outil.class);

		// Création des publications
		Outil pubs1 = Outil.builder().date(new Date()).source("github").build();
		outilRepository.save(pubs1);

	}
}
