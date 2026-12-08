package com.example.interview.controller;

import java.net.URI;

import com.fasterxml.jackson.databind.JsonNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
public class TeamsController {
    private static final Logger log = LoggerFactory.getLogger(TeamsController.class);

    private final RestClient restClient;
    private final URI teamsUri;

    public TeamsController(RestClient restClient, @Value("${teams.base-url}") String baseUrl) {
        this.restClient = restClient;
        this.teamsUri = UriComponentsBuilder.fromUriString(baseUrl)
                .pathSegment("teams", "all")
                .build()
                .toUri();
    }

    @GetMapping("/teams")
    public JsonNode getTeams() {
        log.info("Calling upstream GET {}", teamsUri);
        try {
            var response = restClient.get().uri(teamsUri).retrieve().toEntity(JsonNode.class);
            log.info("Upstream GET {} returned HTTP {}", teamsUri, response.getStatusCode().value());
            return response.getBody();
        } catch (RestClientResponseException ex) {
            log.warn("Upstream GET {} returned HTTP {}", teamsUri, ex.getStatusCode().value());
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Unable to fetch teams", ex);
        } catch (RestClientException ex) {
            log.warn("Upstream GET {} failed", teamsUri, ex);
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Unable to fetch teams", ex);
        }
    }
}
