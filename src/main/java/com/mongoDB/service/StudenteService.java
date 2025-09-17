package com.mongoDB.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mongoDB.entities.Studente;
import com.mongoDB.repository.StudenteRepository;

@Service
public class StudenteService {

	@Autowired
	private StudenteRepository studenteRepository;

	public Studente crea(Studente studente) {

		return studenteRepository.save(studente);
	}
}
