package com.rasedi.sdk;

import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.Security;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/**
 * Internal class for handling Ed25519/RSA/EC signing and authentication logic.
 */
public class Auth {
    private final String privateKeyPem;
    private final String keyId;

    static {
        Security.addProvider(new BouncyCastleProvider());
    }

    /**
     * Initializes the Auth helper.
     * @param privateKeyPem The private key in PEM format.
     * @param keyId The secret key (used as keyId in hashing).
     */
    public Auth(String privateKeyPem, String keyId) {
        this.privateKeyPem = privateKeyPem;
        this.keyId = keyId;
    }

    /**
     * Returns the key ID used for auth.
     * @return The key ID string.
     */
    public String getKeyId() {
        return keyId;
    }

    /**
     * Generates a cryptographic signature based on the method and URL.
     * Supports Ed25519, RSA, and EC keys.
     * @param method The HTTP method (GET, POST, etc.).
     * @param relativeUrl The relative URL being called.
     * @return Base64-encoded signature string.
     * @throws Exception If key parsing or signing fails.
     */
    public String makeSignature(String method, String relativeUrl) throws Exception {
        String rawSign = method + " || " + keyId + " || " + relativeUrl;
        byte[] data = rawSign.getBytes(StandardCharsets.UTF_8);

        PrivateKey privateKey = parsePrivateKey(privateKeyPem);
        
        String algo;
        String keyAlgo = privateKey.getAlgorithm();
        
        if ("RSA".equals(keyAlgo)) {
            algo = "SHA256withRSA";
        } else if ("EC".equals(keyAlgo)) {
            algo = "SHA256withECDSA";
        } else if ("Ed25519".equals(keyAlgo) || "EdDSA".equals(keyAlgo)) {
            algo = "Ed25519";
        } else {
            throw new IllegalArgumentException("Unsupported key algorithm: " + keyAlgo);
        }

        Signature signer = Signature.getInstance(algo, "BC"); // Use BC provider for consistency
        signer.initSign(privateKey);
        signer.update(data);
        byte[] signature = signer.sign();

        return Base64.getEncoder().encodeToString(signature);
    }

    private PrivateKey parsePrivateKey(String pem) throws Exception {
        String cleanPem = pem
            .replace("-----BEGIN PRIVATE KEY-----", "")
            .replace("-----END PRIVATE KEY-----", "")
            .replaceAll("\\s", "");

        byte[] encoded = Base64.getDecoder().decode(cleanPem);
        PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(encoded);

        // Try RSA
        try {
            return KeyFactory.getInstance("RSA", "BC").generatePrivate(keySpec);
        } catch (Exception e) {
            // Not RSA
        }

        // Try EC
        try {
            return KeyFactory.getInstance("EC", "BC").generatePrivate(keySpec);
        } catch (Exception e) {
            // Not EC
        }

        // Try Ed25519
        try {
            return KeyFactory.getInstance("Ed25519", "BC").generatePrivate(keySpec);
        } catch (Exception e) {
             // Try standard Java name if BC differs or if not using BC for factory
             try {
                return KeyFactory.getInstance("EdDSA").generatePrivate(keySpec);
             } catch (Exception ex) {
                 // ignore
             }
        }
        
        throw new IllegalArgumentException("Could not parse private key (RSA, EC, or Ed25519)");
    }
}
