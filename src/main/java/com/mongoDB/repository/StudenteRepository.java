package com.mongoDB.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.mongoDB.entities.Studente;

@Repository
public interface StudenteRepository extends MongoRepository<Studente,String> {

}
