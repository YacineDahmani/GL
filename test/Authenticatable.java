package school;

public interface Authenticatable {
    boolean login(String password);
    void logout();
}