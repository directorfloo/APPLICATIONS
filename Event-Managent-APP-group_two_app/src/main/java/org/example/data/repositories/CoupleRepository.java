package org.example.data.repositories;

<<<<<<< HEAD
import org.example.data.models.Couple;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CoupleRepository extends MongoRepository<Couple, String> {
}
=======
import org.example.data.models.Contract;
import org.example.data.models.Couple;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CoupleRepository extends MongoRepository<Couple,String> {
}
>>>>>>> 03a658ea1225573e486c4a6ec96ef21dc5c7bf49
