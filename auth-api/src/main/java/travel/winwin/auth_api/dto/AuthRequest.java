package travel.winwin.auth_api.dto;

public record AuthRequest(
        String email,
        String password
) {}
