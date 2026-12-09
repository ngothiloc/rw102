package org.example.backend.common;

public class StringCommon {
    public static final String EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    public static final String PASS_REGEX = "^(?=\\S{8,20}$)(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%^&+!]).*$";
    public static final String NUMBER_REGEX = "^[0-9]+$";
}
