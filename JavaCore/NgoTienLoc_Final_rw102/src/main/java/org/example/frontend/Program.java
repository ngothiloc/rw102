package org.example.frontend;
import java.util.Scanner;
public class Program {

    public static void main(String[] args) {
        LoginFunction loginFunction = new LoginFunction();
        MenuFunction menuFunction = new MenuFunction();

        Scanner scanner = new Scanner(System.in);

        while (true) {
//            menuFunction.menu();
            boolean isLogin = loginFunction.login();

            if (isLogin){
                menuFunction.menu();
                break;
            }
        }
    }
}
