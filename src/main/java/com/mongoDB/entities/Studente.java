package com.mongoDB.entities;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import lombok.Data;

@Document(collection = "student")
@Data
public class Studente {

	@Id
	private String id;
	// se il nome del campo è uguale a quello utilizzato nel json l'annotazione non
	@Field(name = "nome") // è necessaria
	private String nome;

	@Field(name = "email")
	private String email;

	@Field(name = "data_nascita")
	private String dataNascita;

	@Field(name = "facolta")
	private Facolta facolta;

	private List<Corso> listCorsi;

	//se la classe che rappresenta la collezione ha più di un costruttore 
	// è necessario marcare il costruttore con l'annotazione @PersistenceConstructor(deprecata) 
	//sostituita da @PersistenceCreator che serve a spring per capire quale costruttore utilizzare 
	//per la deserializzazione dell'oggetto da db
}
