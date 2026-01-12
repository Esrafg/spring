package tn.enis;

import java.util.Date;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

import lombok.AllArgsConstructor;
import tn.enis.beans.PublicationBean;
import tn.enis.dao.EnseignantChercheurRepository;
import tn.enis.dao.EtudiantRepository;
import tn.enis.dao.MemberRepository;
import tn.enis.entities.EnseignantChercheur;
import tn.enis.entities.Etudiant;
import tn.enis.proxies.PublicationProxyService;
import tn.enis.services.IMemberService;
import tn.enis.services.MemberImpl;

@AllArgsConstructor

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class MembreApp2Application implements CommandLineRunner {
	private MemberImpl memberService; // Injection du service

	public MemberRepository memberRepository;
	public EtudiantRepository etudiantRepository;
	public EnseignantChercheurRepository ensRepository;
	public PublicationProxyService pubProxy;

	public static void main(String[] args) {
		SpringApplication.run(MembreApp2Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Etudiant e1 = Etudiant.builder().cin("1234").nom("esra").prenom("fg")
				.dateNaissance(new Date(System.currentTimeMillis())).cv("cv_esra.pdf").email("esra@enis.tn")
				.password("esrafg123").dateInscription(new Date(System.currentTimeMillis())).diplome("cycle")
				.encadrant(null).build();

		etudiantRepository.save(e1);
		EnseignantChercheur ens1 = EnseignantChercheur.builder().cin("1478").nom("Ben").prenom("Ali")
				.dateNaissance(new Date(System.currentTimeMillis())).cv("cv_esra.pdf").email("esra@enis.tn")
				.password("esrafg123").grade("Professeur").etablissement("Enis")

				.build();

		ensRepository.save(ens1);

		Etudiant e2 = Etudiant.builder().cin("5678").nom("Youssef").prenom("Amine")
				.dateNaissance(new Date(System.currentTimeMillis())).cv("cv_youssef.pdf").email("youssef@enis.tn")
				.password("youssef123").dateInscription(new Date(System.currentTimeMillis())).diplome("Cycle")
				.encadrant(ens1) // affectation
				.build();

		etudiantRepository.save(e2);
		List<Etudiant> etudiantsEncadres = etudiantRepository.findByEncadrant(ens1);
		System.out.println("Liste des étudiants encadrés par " + ens1.getNom() + " :");
		for (Etudiant e : etudiantsEncadres) {
			System.out.println("- " + e.getNom() + " " + e.getPrenom());
		}

		List<EnseignantChercheur> professeurs = memberService.findByGrade("Professeur");
		System.out.println("Enseignants de grade 'Professeur' :");
		professeurs.forEach(ens -> System.out.println("- " + ens.getNom() + ens.getPrenom()));

		List<EnseignantChercheur> ensEtab = memberService.findByEtablissement("ENIS");
		System.out.println("Enseignants de l'établissement ENIS :");
		ensEtab.forEach(ens -> System.out.println("- " + ens.getNom()));
		
		
		PublicationBean pub=pubProxy.findPublicationById(1L);
		System.out.println(pub.getTitre());
		memberService.affecterauteurTopublication(1L, 1L);
		memberService.affecterauteurTopublication(1L, 2L);
		memberService.affecterauteurTopublication(2L, 2L);
		memberService.affecterauteurTopublication(2L, 3L);

	}
}
