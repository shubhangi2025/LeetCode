package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class FizzBuzz {

    public static void main(String[] args){
        String[] fizzBussArray = checkFizzBuzz(15);
        Arrays.stream(fizzBussArray).forEach(System.out::println);

    }

    public static String[] checkFizzBuzz(int n) {
        ArrayList<String> outputString = new ArrayList();

        for(int i=1; i<=n; i++)
        {
            if(i % 3 == 0)
                outputString.add("Fizz");
            else if(i % 5 == 0)
                outputString.add("Buzz");
            else if(i%3 == 0 && i%5 == 0)
                outputString.add("FizzBuzz");
            else
                outputString.add(i + "");
        }
        String[] array = outputString.toArray(new String[outputString.size()]);
        return array;
    }
}
