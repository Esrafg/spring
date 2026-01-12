package tn.enis.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import tn.enis.beans.PublicationBean;
import tn.enis.dao.EnseignantChercheurRepository;
import tn.enis.dao.EtudiantRepository;
import tn.enis.dao.MemberRepository;
import tn.enis.dao.MembrePubRepository;
import tn.enis.entities.EnseignantChercheur;
import tn.enis.entities.Etudiant;
import tn.enis.entities.Membre;
import tn.enis.entities.Membre_Pub_Id;
import tn.enis.entities.Membre_Publication;
import tn.enis.proxies.PublicationProxyService;

@Service

@AllArgsConstructor

public class MemberImpl implements IMemberService {

	@Autowired
	MembrePubRepository mbPubRepository;
	MemberRepository memberRepository;

	EnseignantChercheurRepository enseignantRepository;
	PublicationProxyService pubProxy;

	EtudiantRepository etudiantRepository;

	public Membre addMember(Membre m) {

		memberRepository.save(m);

		return m;

	}

	public void deleteMember(Long id) {

		memberRepository.deleteById(id);

	}

	public Membre updateMember(Membre m) {

		return memberRepository.saveAndFlush(m);

	}

	public Membre findMember(Long id) {

		Membre m = (Membre) memberRepository.findById(id).get();

		return m;

	}

	public List<Membre> findAll() {

		return memberRepository.findAll();

	}

	public Membre findByCin(String cin) {

		return memberRepository.findByCin(cin);

	}

	public Membre findByEmail(String email) {

		return memberRepository.findByEmail(email);

	}

	public List<Membre> findByNom(String c) {

		return memberRepository.findByNomStartingWith(c);

	}

	public List<Etudiant> findByDiplome(String diplome) {

		return etudiantRepository.findByDiplome(diplome);

	}

	// recherche spécifique des enseignants

	public List<EnseignantChercheur> findByGrade(String grade) {

		return enseignantRepository.findByGrade(grade);

	}

	public List<EnseignantChercheur> findByEtablissement(String etablissement) {

		return enseignantRepository.findByEtablissement(etablissement);

	}

	// affecter un etudiant a un enseignat

	public void affecterEtudiantEnseignat(Long idEtd, Long idEns) {

		Etudiant etd1 = (Etudiant) etudiantRepository.findById(idEtd).get();

		EnseignantChercheur ens1 = (EnseignantChercheur) enseignantRepository.findById(idEns).get();

		etd1.setEncadrant(ens1);

		etudiantRepository.save(etd1);

	}

	// afficher la liste des etudiant encadré pas un ens

	public List<Etudiant> findByEncadrant(EnseignantChercheur ens) {

		return etudiantRepository.findByEncadrant(ens);

	}

	public void affecterauteurTopublication(Long idauteur, Long idpub) {
		Membre mbr = memberRepository.findById(idauteur).get();
		Membre_Publication mbs = new Membre_Publication();
		mbs.setAuteur(mbr);
		mbs.setId(new Membre_Pub_Id(idpub, idauteur));
		mbPubRepository.save(mbs);
	}

	public List<PublicationBean> findPublicationparauteur(Long idauteur) {
		List<PublicationBean> pubs = new ArrayList<PublicationBean>();
		List<Membre_Publication> idpubs = mbPubRepository.findpubId(idauteur);
		idpubs.forEach(s -> {
			System.out.println(s);
			pubs.add(pubProxy.findPublicationById(s.getId().getPublication_id()));
		});
		return pubs;
	}

}