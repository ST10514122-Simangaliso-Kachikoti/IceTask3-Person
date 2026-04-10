package com.mycompany.icetask3;
import java.util.Scanner;


public class ICETask3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter your name: ");
        String inputName = scanner.nextLine();
        
        Person person = new Person(inputName);
        
        boolean isValid = person.validName();
        String result = person.feedback(isValid);
        
        System.out.println(result);
        
        scanner.close();
    }

    
}
