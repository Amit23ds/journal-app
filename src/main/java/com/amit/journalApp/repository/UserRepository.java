package com.amit.journalApp.repository;

import com.amit.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId>{
    User findByUsername(String username);
    void deleteByUsername(String username);
}
