package com.mongofut.app.repository;


import org.springframework.data.mongodb.repository.MongoRepository;

import com.mongofut.app.entity.Asociacion;

public interface AsociacionRepository extends MongoRepository<Asociacion, String>{

}