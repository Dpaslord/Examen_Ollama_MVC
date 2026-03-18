package org.example.examenspringboot.model;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Model class representing a user in the database.
 * This class maps to a document in the "Users" collection.
 */
@Data
@Document(collection = "Users")
public class UsersDB {

    /**
     * The unique identifier assigned to the user by the database.
     */
    private String _id;

    /**
     * The email address associated with the user.
     */
    private String email;

    /**
     * The password associated with the user account.
     */
    private String password;
}
