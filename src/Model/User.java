package Model;

public class User {
    private int id;
    private String username;
    private String password;
    
    // Constructor isi
    public User(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }
    
    // GETTER SETTER
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return username;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
}
