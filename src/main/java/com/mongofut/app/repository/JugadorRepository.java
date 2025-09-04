package com.mongofut.app.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.mongofut.app.entity.Jugador;

public interface JugadorRepository extends MongoRepository<Jugador, String> {

}