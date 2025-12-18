package oosdLabP1;

public class User {
    private String username;
    private String password;
    private String userType;

    public User(String username, String password, String userType) {
        this.username = username;
        this.password = password;
        this.userType = userType;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getUserType() {
        return userType;
    }
}

//sample part 2

//import java.io.Serializable;

//public class User implements Serializable {

   // private String username;
    //private String password;
    //private String userType;

   // public User(String username, String password, String userType) {
       // this.username = username;
        //this.password = password;
//this.userType = userType;
//}

     //public String getUsername() { return username; }
    //public String getPassword() { return password; }
    //public String getUserType() { return userType; }
//}
