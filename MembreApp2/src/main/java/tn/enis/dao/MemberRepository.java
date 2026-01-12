	package tn.enis.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.enis.entities.Membre;

public interface MemberRepository extends JpaRepository<Membre,Long>
{

Membre findByCin(String cin);
List<Membre>findByNomStartingWith(String caractere);
Membre findByEmail(String email);

}