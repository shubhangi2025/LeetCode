package org.example;

public class RunningSumProblem {

    public static void main(String[] args) {

        int input[] = new int[]{1,2,3,4,5};
        int output[] = getRunningSum(input);
        for(int num:output) {
            System.out.println(num);
        }


    }

    public static int[] getRunningSum(int[] input) {
        int[] sumArray = new int[input.length];
        int sum = input[0];
        sumArray[0] = input[0];
        for(int i=1; i<input.length; i++) {
            sumArray[i] = sum + input[i];
            sum =+ input[i];
        }

        return sumArray;
    }

}
