package org.example.data.repositories;

<<<<<<< HEAD
import org.example.data.models.Wedding;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface WeddingRepository extends MongoRepository<Wedding,String> {
}
=======

import org.example.data.models.Vendor;
import org.example.data.models.Wedding;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface WeddingRepository extends MongoRepository<Wedding,String> {
}
>>>>>>> 03a658ea1225573e486c4a6ec96ef21dc5c7bf49
