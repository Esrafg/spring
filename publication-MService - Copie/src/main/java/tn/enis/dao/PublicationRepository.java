package tn.enis.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.webmvc.RepositoryRestController;

import tn.enis.entities.Publication;

@RepositoryRestController
public interface PublicationRepository extends JpaRepository<Publication, Long> {
}
