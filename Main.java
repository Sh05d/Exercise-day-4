package org.example;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        Scanner scanner= new Scanner(System.in);

        //Question 1
        for(int i = 1; i<= 100; i++){
            if( i % 3 == 0 && i % 5 == 0){
                System.out.println("FizzBuzz");
                continue;
            }
            else if( i % 3 == 0){
                System.out.println("Fizz");
                continue;
            }
            else if( i % 5 == 0){
                System.out.println("Buzz");
                continue;
            }
            System.out.println(i);
        }


        //Question 2
        System.out.print("Input a string: ");
        String input = scanner.nextLine();

        int lengthOfWord = input.length();

        System.out.print("Reverse sting: ");
        for(int i = lengthOfWord-1; i >= 0; i--) {
            System.out.print(input.charAt(i));
        }


        //Question 3
        System.out.println("\nEnter number to find the factorial value");
        int number = scanner.nextInt();
        int factorial = 1;

        for(int i = number; i > 0 ;i--){
            factorial *= i;
        }
        System.out.println("The factorial value is: "+factorial);


        //Question 4
        System.out.println("Enter the base number");
        int base = scanner.nextInt();
        System.out.println("Enter the power number");
        int power = scanner.nextInt();
        int result = 1;

        for(int i =1; i <= power; i++){
            result *= base;
        }
        System.out.println("The result is : "+result);


        //Question 5
        System.out.println("Enter the start of set of numbers");
        int start = scanner.nextInt();
        System.out.println("Enter the end of set of numbers");
        int end = scanner.nextInt();

        int sumOfOod = 0;
        int sumOfEven = 0;

        for(int i = start; i <= end; i++){
            if( i % 2 == 1){
                sumOfOod += i;
            }
            else if( i % 2 == 0){
                sumOfEven += i;
            }
        }
        System.out.println("the sum of odd numbers is : "+sumOfOod);
        System.out.println("the sum of even numbers is : "+sumOfEven);


        //Question 6
        System.out.println("Enter a positive integer");
        int integer = scanner.nextInt();
        boolean isPrime = true;

        for(int i = 1; i < 10; i++){
            if(integer == i || i == 1) continue; // This line prevents the next condition from being true when i equals 1 or the entered number.
            else if(integer % i == 0 || integer == 1) {  // The number is prime unless it is 1 or can be divided by another number
                isPrime = false;
                System.out.println(integer+" is NOT Prime");
                break;
            }
        }
        if(isPrime)
            System.out.println(integer+" is Prime");


        //Question 7
        for(int i =1; i <= 4; i++){
            System.out.println("Week "+i);
            for(int j = 1; j <= 7; j++){
                System.out.println("Day "+j);
            }
        }


        //Question 8
        System.out.println("Enter word");
        String word = scanner.nextLine();

        int wordLength = word.length();

        boolean isPalindrome = true;
        // the loop goes through half the length to compare start and end sides together
        for(int i = 0 ; i < (wordLength/2); i++){
            if(word.charAt(i) != word.charAt(wordLength-1-i)){ //The word is a palindrome unless the letters on both sides don't match
                System.out.println("is not Palindrome");
                isPalindrome = false;
                break;
            }
        }
        if(isPalindrome)
            System.out.println(word+" is Palindrome");


    }
}
