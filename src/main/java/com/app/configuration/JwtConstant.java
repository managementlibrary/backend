package com.app.configuration;

import java.nio.charset.StandardCharsets;

public class JwtConstant {

    public static final String JWT_HEADER = "Authorization";

    public static final String SECRET_KEY = loadSecret();

    private static String loadSecret() {
        String secret = System.getenv("JWT_SECRET");

        if (secret == null ||
                secret.getBytes(StandardCharsets.UTF_8).length < 32) {
            throw new IllegalStateException(
                    "JWT_SECRET must be configured and at least 32 bytes"
            );
        }

        return secret;
    }
}