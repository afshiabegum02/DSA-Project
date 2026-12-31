package service;

public class AuthService {
    // Demo credentials for the academic prototype. Change before any real deployment.
    public boolean login(String username, String password) {
        return "admin".equals(username) && "admin123".equals(password);
    }
}
