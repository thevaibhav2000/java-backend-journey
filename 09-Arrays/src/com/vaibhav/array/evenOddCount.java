package com.vaibhav.array;

public class evenOddCount {
    public static void main(String[] args) {
        int[] numbers = {87, 45, 23, 98, 54, 76};
        int evenCount =0;
        int oddCount =0;
        for (int i = 0; i < numbers.length; i++) {
            if(numbers[i]%2==0){
                evenCount++;
            }else {
                oddCount++;
            }
        }
        System.out.println("count of even number is : "+evenCount);
        System.out.println("count of odd number is : "+ oddCount);
    }
}
