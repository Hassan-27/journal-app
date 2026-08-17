package com.hassan.journalApp.repository;

import com.hassan.journalApp.entity.JournalEntry;
import com.hassan.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId> {
    User findByUserName(String username);

    User deleteByUserName(String username);
}
