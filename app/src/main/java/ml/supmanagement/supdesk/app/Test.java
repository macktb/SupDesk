package ml.supmanagement.supdesk.app;

import java.time.LocalDate;

public class Test {
    public static void main(String[] args) {
        String configLoc = System.getProperty("config.location");
        System.out.println(System.getProperty("java.home"));
        System.out.println("java.class.path "+System.getProperty("java.class.path"));
        /*for (int i = 0; i < 10; i++) {
            System.out.println(LocalDate.now().plusMonths(i).toString());;
        }*/
    }
}
