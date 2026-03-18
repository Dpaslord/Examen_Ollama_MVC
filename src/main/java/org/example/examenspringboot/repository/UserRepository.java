package org.example.examenspringboot.repository;

import org.example.examenspringboot.model.UsersDB;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for managing user data.
 * Extends {@link MongoRepository} for generic CRUD operations on {@link UsersDB} objects.
 */
@Repository
public interface UserRepository extends MongoRepository<UsersDB,String> {

    /**
     * Finds a user in the database by their email address.
     *
     * @param email The email address to search for.
     * @return An Optional containing the user if found, otherwise empty.
     */
    Optional<UsersDB> findUsersDBByEmail(String email);

}
