package bd.edu.seu.restaurant.model;

public class AdminLoginModel
{
    private String number;
    private String password;

    public AdminLoginModel(String number, String password) {
        this.number = number;
        this.password = password;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
