package com.mycompany.icetask3;

public class Person {

    private String name;

    public Person(String inName) {
        name = inName;
    }

    public boolean validName() {
        boolean returnVal = false;
        char[] nameArr = name.toCharArray();
        int count = 0;
        if (nameArr.length <= 15) {
            for (int i = 0; i < nameArr.length; i++) {
                if (Character.isUpperCase(nameArr[i])) count++;
            }
            if (count >= 2) returnVal = true;
        }
        return returnVal;
    }

    public String feedback(boolean input) {
        if (input == true) {
            return "properly logged in";
        } else {
            return "could not login";
        }
    }
}

