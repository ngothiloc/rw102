package org.example.frontend;

import org.example.backend.common.StringCommon;
import org.example.backend.controller.AccountController;

import java.util.Scanner;

public class LoginFunction {
    private AccountController accountController;

    private Scanner scanner;

    public LoginFunction() {
        this.scanner = new Scanner(System.in);
        this.accountController = new AccountController();
    }

    public boolean login() {

        System.out.println("=== ĐĂNG NHẬP ===");
        String email;
        String password;
        while (true) {
            System.out.print("Nhap email: ");
            email = scanner.nextLine();

            if (!email.matches(StringCommon.EMAIL_REGEX)) {
                System.err.println("email không đúng định dạng");
                continue;
            }


            if (!accountController.checkEmailExists(email, null)) {
                System.err.println("email này khong tồn tại");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhap password: ");
            password = scanner.nextLine();

            if (!password.matches(StringCommon.PASS_REGEX)) {
                System.err.println("password không đúng định dạng");
                continue;
            }

            if (!accountController.checkAccExists(email, password)) {
                System.err.println("email hoac pass chua dung!!!");
                continue;
            }
            break;
        }
        System.out.println("Đăng nhập thành công!");
        return true;
    }
}