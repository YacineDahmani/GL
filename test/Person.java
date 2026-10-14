package school;

public abstract class Person implements Authenticatable {
    protected String id;
    protected String fullName;
    private String passwordHash;

    public Person(String id, String fullName, String passwordHash) {
        this.id = id;
        this.fullName = fullName;
        this.passwordHash = passwordHash;
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    @Override
    public boolean login(String password) {
        return password != null && password.equals(this.passwordHash);
    }

    @Override
    public void logout() {
        // Session teardown
    }

    public abstract void displayRole();
}