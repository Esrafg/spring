package tn.enis.entities;

import java.io.Serializable;
import java.util.Date;

import java.util.Collection;

import java.util.List;





import jakarta.persistence.CascadeType;

import jakarta.persistence.DiscriminatorValue;

import jakarta.persistence.Entity;

import jakarta.persistence.ManyToOne;

import jakarta.persistence.OneToMany;

import lombok.Builder;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;


@Data

@Entity
@DiscriminatorValue("ens")
@Getter
@Setter
@NoArgsConstructor
public class EnseignantChercheur extends Membre implements Serializable{

	

	    private String grade;

	    private String etablissement;

	    

	    @Builder

	    public EnseignantChercheur(@NonNull String cin, @NonNull String nom, @NonNull String prenom, @NonNull Date dateNaissance, @NonNull String cv,

	    		@NonNull String email, @NonNull String password,String grade,String etablissement){

	        super(cin, nom, prenom, dateNaissance,  cv, email, password); 

	        this.grade = grade;

	        this.etablissement = etablissement;

	    }



}