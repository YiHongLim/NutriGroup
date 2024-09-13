package coms309;

public class Profile {

    private String name;
    private String username;
    private String password;

    public Profile() {

    }

    public String getName() {return name;}

    public String getUsername() {return username;}

    public String getPassword() {return password;}

    public void setName(String name) {this.name = name;}

    public void setUsername(String username) {this.username = username;}

    public void setPassword(String password) {this.password = password;}

    public String toStr() {
        return "Profile [name=" + name + ", username=" + username + ", password=" + password + "]";
    }
}
