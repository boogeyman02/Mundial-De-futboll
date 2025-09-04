package com.mongofut.app.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.mongofut.app.entity.Competicion;

public interface CompeticionRepository extends MongoRepository<Competicion, String> {

}