
package tn.enis.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.webmvc.RepositoryRestController;

import tn.enis.entities.Evenement;

@RepositoryRestController
public interface EvenementRepository extends JpaRepository<Evenement, Long> {
}
