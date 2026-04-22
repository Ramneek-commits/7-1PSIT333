package web.service;

public class LoginService {

    public static boolean login(String username, String password, String dob) {
        if (username == null || password == null || dob == null) {
            return false;
        }

        username = username.trim();
        password = password.trim();
        dob = dob.trim();

        System.out.println("CHECK USERNAME = [" + username + "]");
        System.out.println("CHECK PASSWORD = [" + password + "]");
        System.out.println("CHECK DOB      = [" + dob + "]");

        return "ahsan".equals(username)
                && "ahsan_pass".equals(password)
                && "1990-01-01".equals(dob);
    }
}