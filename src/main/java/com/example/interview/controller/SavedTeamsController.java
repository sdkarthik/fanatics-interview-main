package com.example.interview.controller;

import java.sql.SQLException;

import com.example.interview.service.SavedTeamService;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@Profile("postgres")
@RestController
@RequestMapping("/saved-teams")
public class SavedTeamsController {
    // [NEW FIELD] Delegate team operations to the service.
    private final SavedTeamService service;

    // [EXISTING - MODIFIED] Spring supplies the service when the profile is active.
    public SavedTeamsController(SavedTeamService service) {
        this.service = service;
    }

    // [EXISTING - MODIFIED] Translate a rejected name into an HTTP 400 response.
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SavedTeam save(@RequestBody NewTeam team) throws SQLException {
        String name = team.name();
        try {
            return new SavedTeam(service.save(name), name);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage(), ex);
        }
    }

    // [EXISTING - MODIFIED] Translate a missing row into an HTTP 404 response.
    @GetMapping("/{id}")
    public SavedTeam get(@PathVariable long id) throws SQLException {
        String name = service.findNameById(id);
        if (name == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Saved team not found");
        }
        return new SavedTeam(id, name);
    }

    public record NewTeam(String name) {}

    public record SavedTeam(long id, String name) {}
}
