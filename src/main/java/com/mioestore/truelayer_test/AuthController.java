package com.mioestore.truelayer_test;

import java.util.Map;

import org.apache.hc.core5.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/oauth")
// NOT NEEDED IF USING MSAL
public class AuthController {

    @Autowired
    JwtUtil jwtUtil;

    @PostMapping("/token")
    public Map<String,Object> token(@RequestParam(required = false) String grant_type,
                                     @RequestParam(required = false) String client_id,
                                     @RequestParam(required = false) String client_secret,
                                     @RequestParam(required = false) String scope) {

        System.out.println("==== TOKEN REQUEST RECEIVED ====");
        System.out.println("grant_type: " + grant_type);
        System.out.println("client_id: " + client_id);
        System.out.println("client_secret: " + client_secret);
        System.out.println("scope: " + scope);

        // Step 1: check grant_type
        if (grant_type == null) {
            System.out.println("ERROR: grant_type is missing");
            throw new ResponseStatusException(HttpStatusCode.valueOf(400), "Missing grant_type");
        }
        if (!"client_credentials".equals(grant_type)) {
            System.out.println("ERROR: grant_type invalid");
            throw new ResponseStatusException(HttpStatusCode.valueOf(401), "Invalid grant_type");
        }

        // Step 2: check client_id
        if (client_id == null || client_id.isBlank()) {
            System.out.println("ERROR: client_id is missing");
            throw new ResponseStatusException(HttpStatusCode.valueOf(400), "Missing client_id");
        }

        // Step 3: check client_secret
        if (!"secret123".equals(client_secret)) {
            System.out.println("ERROR: client_secret invalid");
            throw new ResponseStatusException(HttpStatusCode.valueOf(401), "Invalid client credentials");
        }

        // Step 4: check scope
        if (scope == null || scope.isBlank()) {
            System.out.println("WARNING: scope is missing or empty");
        }

        // Step 5: generate token
        String token = jwtUtil.generateToken(client_id, scope);
        System.out.println("SUCCESS: token generated for client_id=" + client_id);

        return Map.of(
                "access_token", token,
                "token_type", "bearer",
                "expires_in", 3600
        );
    }
}
