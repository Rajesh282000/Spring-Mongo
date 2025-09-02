package com.frewall.Spring.Mongo.repository;

import com.frewall.Spring.Mongo.entity.JournalEntry;
import com.frewall.Spring.Mongo.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepo extends MongoRepository<User, ObjectId> {

}
