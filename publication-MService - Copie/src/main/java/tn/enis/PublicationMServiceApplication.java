package tn.enis;

import java.util.Date;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import lombok.AllArgsConstructor;
import tn.enis.dao.PublicationRepository;
import tn.enis.entities.Publication;

@SpringBootApplication
@EnableDiscoveryClient

@AllArgsConstructor

public class PublicationMServiceApplication implements CommandLineRunner{
	PublicationRepository publicationRepository;
	RepositoryRestConfiguration configuration;

	public static void main(String[] args) {
		SpringApplication.run(PublicationMServiceApplication.class, args);}
		public void run(String... args) throws Exception {
			configuration.exposeIdsFor(Publication.class);

		//Création des publications
			Publication pubs1 =
					Publication.builder()
					.type("article")
					.titre("an approach for testing soa systems")
					.dateApparition(new Date()).lien("lien")
					.sourcePdf("pdf")
					.build();
		publicationRepository.save(pubs1);
		
		
		
	
		}}