package com.mongofut.app.repository;

import org.springframework.data.mongodb.repository.MongoRepository;


import com.mongofut.app.entity.Entrenador;

public interface EntrenadorRepository extends MongoRepository<Entrenador, String>{

}
