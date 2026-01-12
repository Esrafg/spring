package tn.enis.beans;

import lombok.Data;

@Data
public class PublicationBean {
	private Long id;

	private String titre;
	private String type;
	private String lien;

	private String sourcePdf;
}
