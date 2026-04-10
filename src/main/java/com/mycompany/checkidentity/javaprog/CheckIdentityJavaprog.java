
package com.mycompany.checkidentity.javaprog;

public class CheckIdentityJavaprog {

     public static boolean CheckIdentity(String name, String surname, int age) {
        if (name.equals("Jack") && surname.equals("Khoza") && age == 25) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        
        String name = "Jack";
        String surname = "Khoza";
        int age = 25;

        boolean result = CheckIdentity(name, surname, age);

        if (result) {
            System.out.println("It is Jack");
        } else {
            System.out.println("This is not Jack");
        }
    }
}
