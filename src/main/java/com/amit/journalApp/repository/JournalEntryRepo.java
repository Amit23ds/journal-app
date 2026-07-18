package com.amit.journalApp.repository;

import com.amit.journalApp.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.boot.autoconfigure.data.mongo.MongoRepositoriesAutoConfiguration;

public interface JournalEntryRepo extends MongoRepository<JournalEntry, ObjectId>{

}
