package com.mongofut.app.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.mongofut.app.entity.Club;
import java.util.List;

public interface ClubRepository extends MongoRepository<Club, String> {
    List<Club> findByNombre(String nombre);
}