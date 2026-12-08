package com.example.interview.service;

import java.sql.SQLException;

import com.example.interview.repository.SavedTeamRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("postgres")
@Service
public class SavedTeamService {
    private static final Logger log = LoggerFactory.getLogger(SavedTeamService.class);
    private final SavedTeamRepository repository;

    SavedTeamService(SavedTeamRepository repository) {
        this.repository = repository;
    }

    public long save(String name) throws SQLException {
        // Apply the name rule before opening a database connection.
        if (name == null || name.isBlank() || name.length() > 255) {
            log.debug("Rejected saved team with an invalid name");
            throw new IllegalArgumentException("Name must have 1 to 255 characters");
        }

        return repository.insert(name);
    }

    public String findNameById(long id) throws SQLException {
        // Return the stored name or null if that ID is missing.
        return repository.findNameById(id);
    }
}
