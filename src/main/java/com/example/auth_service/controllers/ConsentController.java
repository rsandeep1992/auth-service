package com.example.auth_service.controllers;

import org.springframework.security.oauth2.core.endpoint.OAuth2ParameterNames;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.util.HashSet;
import java.util.Set;

@Controller
public class ConsentController {

    private final RegisteredClientRepository registeredClientRepository;

    public ConsentController(RegisteredClientRepository registeredClientRepository) {
        this.registeredClientRepository = registeredClientRepository;
    }

    @GetMapping("/oauth2/consent")
    public String consent(Model model, Principal principal,
                          @RequestParam(OAuth2ParameterNames.CLIENT_ID) String clientId,
                          @RequestParam(OAuth2ParameterNames.SCOPE) String scope,
                          @RequestParam(OAuth2ParameterNames.STATE) String state) {

        // Find the client that is requesting authorization
        RegisteredClient registeredClient = this.registeredClientRepository.findByClientId(clientId);

        // Get details about the client
        String clientName = registeredClient.getClientName();
        Set<String> scopes = registeredClient.getScopes(); // All scopes registered for the client

        // Parse the requested scopes
        Set<String> requestedScopes = new HashSet<>();
        for (String requestedScope : scope.split(" ")) {
            if (scopes.contains(requestedScope)) {
                requestedScopes.add(requestedScope);
            }
        }

        // Add attributes to the model for the Thymeleaf template
        model.addAttribute("clientId", clientId);
        model.addAttribute("clientName", clientName);
        model.addAttribute("username", principal.getName());
        model.addAttribute("scopes", requestedScopes);
        model.addAttribute("state", state);

        // Return the name of the HTML file (without .html)
        return "consent"; // This will look for src/main/resources/templates/consent.html
    }
}