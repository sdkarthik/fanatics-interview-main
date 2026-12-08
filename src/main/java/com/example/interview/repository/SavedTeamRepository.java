package com.example.interview.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

// Algorithm: Insert one team and retrieve it by its generated primary key.
// Why: The database assigns unique IDs and indexes them for direct lookup.
// Time: O(log n + m) for an indexed lookup or insert.
// n is the number of saved teams. m is the length of the team name.
// Space: O(m) in the app for the single team being processed.
@Profile("postgres")
@Repository
public class SavedTeamRepository {
    private static final Logger log = LoggerFactory.getLogger(SavedTeamRepository.class);

    private final String url;
    private final String username;
    private final String password;

    // [EXISTING - MODIFIED] Report the result of the startup table check.
    SavedTeamRepository(@Value("${teams.database.url}") String url,
            @Value("${teams.database.username}") String username,
            @Value("${teams.database.password}") String password) throws SQLException {
        this.url = url;
        this.username = username;
        this.password = password;

        // Create the sample table on first startup and keep existing rows on restart.
        try (var connection = openConnection(); var statement = connection.createStatement()) {
            statement.execute("""
                    CREATE TABLE IF NOT EXISTS saved_teams (
                        id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        name VARCHAR(255) NOT NULL
                    )
                    """);
            log.info("PostgreSQL table saved_teams is ready");
        } catch (SQLException ex) {
            log.error("Could not initialize saved_teams (SQLSTATE {})", ex.getSQLState());
            throw ex;
        }
    }

    public long insert(String name) throws SQLException {
        // Bind the name as data and get the generated ID from the same insert.
        try (var connection = openConnection();
                var statement = connection.prepareStatement("INSERT INTO saved_teams (name) VALUES (?) RETURNING id")) {
            statement.setString(1, name);
            try (var rows = statement.executeQuery()) {
                if (!rows.next()) {
                    throw new SQLException("Insert did not return a team ID");
                }
                long id = rows.getLong("id");
                log.info("Saved team with ID {}", id);
                return id;
            }
        } catch (SQLException ex) {
            log.error("Could not save team (SQLSTATE {})", ex.getSQLState());
            throw ex;
        }
    }

    public String findNameById(long id) throws SQLException {
        // The primary key identifies at most one row.
        try (var connection = openConnection();
                var statement = connection.prepareStatement("SELECT name FROM saved_teams WHERE id = ?")) {
            statement.setLong(1, id);
            try (var rows = statement.executeQuery()) {
                if (!rows.next()) {
                    log.info("No saved team found with ID {}", id);
                    // Let the caller decide how to handle a missing row.
                    return null;
                }
                String name = rows.getString("name");
                log.info("Retrieved saved team with ID {}", id);
                return name;
            }
        } catch (SQLException ex) {
            log.error("Could not retrieve saved team with ID {} (SQLSTATE {})", id, ex.getSQLState());
            throw ex;
        }
    }

    private Connection openConnection() throws SQLException {
        // Each caller uses try-with-resources to close its connection.
        return DriverManager.getConnection(url, username, password);
    }

}
