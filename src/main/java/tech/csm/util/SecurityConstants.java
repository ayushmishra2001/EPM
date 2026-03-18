package tech.csm.util;

public final class SecurityConstants {

    private SecurityConstants() {}

    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String AUTH_HEADER = "Authorization";

    public static final long JWT_EXPIRATION_MS = 60 * 60 * 1000; // 1 hour

    public static final String ROLE_CLAIM = "role";
}
