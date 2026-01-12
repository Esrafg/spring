package tn.enis.services;

import java.util.List;

import tn.enis.beans.PublicationBean;
import tn.enis.entities.EnseignantChercheur;
import tn.enis.entities.Etudiant;
import tn.enis.entities.Membre;

public interface IMemberService {

	// Crud sur les membres

	public Membre addMember(Membre m);

	public void deleteMember(Long id);

	public Membre updateMember(Membre p);

	public Membre findMember(Long id);

	public List<Membre> findAll();

	// Filtrage par propriété

	public Membre findByCin(String cin);

	public Membre findByEmail(String email);

	public List<Membre> findByNom(String nom);

	// recherche spécifique des étudiants

	public List<Etudiant> findByDiplome(String diplome);

	// recherche spécifique des enseignants

	public List<EnseignantChercheur> findByGrade(String grade);

	public List<EnseignantChercheur> findByEtablissement(String

	etablissement);

	// affecter un etudiant a un enseignat

	public void affecterEtudiantEnseignat(Long idEtd, Long idEns);

	// afficher la liste des etudiant encadré pas un ens

	public List<Etudiant> findByEncadrant(EnseignantChercheur ens);

	public void affecterauteurTopublication(Long idauteur, Long idpub);

	public List<PublicationBean> findPublicationparauteur(Long idauteur);

}