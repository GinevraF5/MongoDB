package com.mongoDB.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mongoDB.entities.Studente;
import com.mongoDB.service.StudenteService;

@RestController
@RequestMapping("/api/studente")
public class StudenteController {

	@Autowired
	private StudenteService studenteService;

	@PostMapping("/crea")
	public Studente creaStudente(@RequestBody Studente studente) {

		return studenteService.crea(studente);
	}
}
