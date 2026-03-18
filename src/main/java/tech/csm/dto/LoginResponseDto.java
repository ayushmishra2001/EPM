package tech.csm.dto;

public class LoginResponseDto {

    private String token;
    private String message;

    // ---- default constructor (required for Jackson) ----
    public LoginResponseDto() {
    }

    // ---- constructor used by AuthController ----
    public LoginResponseDto(String token, String message) {
        this.token = token;
        this.message = message;
    }

    // ---- getters & setters ----
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
