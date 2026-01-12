package tn.enis.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import tn.enis.entities.EnseignantChercheur;
import tn.enis.entities.Etudiant;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
List<Etudiant>findByDiplome(String diplome);
List<Etudiant>findByDiplomeOrderByDateInscriptionDesc(String diplome);
List<Etudiant> findByEncadrant(EnseignantChercheur encadrant);

}