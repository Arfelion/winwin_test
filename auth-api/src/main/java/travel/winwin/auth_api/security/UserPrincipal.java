package travel.winwin.auth_api.security;

import java.util.UUID;

public record UserPrincipal(
        UUID id,
        String email
) {}
