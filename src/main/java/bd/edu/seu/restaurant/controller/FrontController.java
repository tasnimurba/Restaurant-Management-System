package bd.edu.seu.restaurant.controller;

import bd.edu.seu.restaurant.HelloApplication;
import javafx.scene.input.MouseEvent;

public class FrontController {


    public void loginToBook(MouseEvent event)
    {
        HelloApplication.changeScene("login");
    }


    public void loginAsAdmin(MouseEvent event)
    {
        HelloApplication.changeScene("login-as-admin");
    }


//customer er acc na thakle
    public void sign()
    {
        HelloApplication.changeScene("register");
    }




    public void services()
    {
        HelloApplication.changeScene("services");
    }

    public void menu()
    {
        HelloApplication.changeScene("menu");
    }


    public void home()
    {
        HelloApplication.changeScene("front-page");
    }

}
