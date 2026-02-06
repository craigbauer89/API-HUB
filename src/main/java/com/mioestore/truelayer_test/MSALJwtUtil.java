package com.mioestore.truelayer_test;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import com.nimbusds.jose.JWSVerifier;
import com.nimbusds.jose.crypto.RSASSAVerifier;
import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jwt.SignedJWT;
import java.net.URL;
import java.security.interfaces.RSAPublicKey;
import java.text.ParseException;
import java.util.Date;

@Component
public class MSALJwtUtil {

	//Azure AD publishes public keys at a URL like:
    private final String JWKS_URL = "https://login.microsoftonline.com/{tenant-id}/discovery/v2.0/keys";
    private final String EXPECTED_AUDIENCE = "your-api-id";
    private final String EXPECTED_ISSUER = "https://sts.windows.net/{tenant-id}/";

    public void validate(String token) throws Exception {
        SignedJWT signedJWT = SignedJWT.parse(token);
//You fetch the JWKS and use the key that matches the token’s kid header to validate the signature.
        // 1️⃣ Fetch Azure AD public keys
        JWKSet jwkSet = JWKSet.load(new URL(JWKS_URL));
        JWK jwk = jwkSet.getKeyByKeyId(signedJWT.getHeader().getKeyID());

        if (jwk == null) {
            throw new Exception("Unable to find matching JWK for token");
        }

        RSAPublicKey publicKey = (RSAPublicKey) jwk.toRSAKey().toPublicKey();

        // 2️⃣ Verify signature
        JWSVerifier verifier = new RSASSAVerifier(publicKey);
        if (!signedJWT.verify(verifier)) {
            throw new Exception("Invalid JWT signature");
        }

        // 3️⃣ Verify claims: issuer, audience, expiry
        if (!signedJWT.getJWTClaimsSet().getIssuer().equals(EXPECTED_ISSUER)) {
            throw new Exception("Invalid issuer");
        }

        if (!signedJWT.getJWTClaimsSet().getAudience().contains(EXPECTED_AUDIENCE)) {
            throw new Exception("Invalid audience");
        }

        if (signedJWT.getJWTClaimsSet().getExpirationTime().before(new Date())) {
            throw new Exception("Token expired");
        }

        // ✅ If no exception, token is valid
    }
}