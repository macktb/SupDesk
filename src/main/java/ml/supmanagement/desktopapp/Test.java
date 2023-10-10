package ml.supmanagement.desktopapp;

import ml.supmanagement.desktopapp.model.Payment;

import java.time.LocalDate;

public class Test {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            System.out.println(LocalDate.now().plusMonths(i).toString());;
        }
    }
}
