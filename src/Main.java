import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);

        /// Problem 10
        /*System.out.print("Enter the years: ");
        int years=input.nextInt(); double balance=1000;
        for (int i=1; i<years+1; i++){
            balance+=balance*0.05;
            System.out.printf("Year %d: $%.2f %n", i, balance);
        }*/

        /// Problem 9
        /*for (int i=1; i<51; i++) {
            if (i%3==0 && i%5==0){
                System.out.print("FizzBuzz, ");
            }
            else if (i%3==0){
                System.out.print("Fizz, ");
            }
            else if(i%5==0){
                System.out.print("Buzz, ");
            }
            else System.out.print(i+", ");
        }*/

        /// Problem 8
        /*int population=100000, year=0;
        while(population<200000){
            population+=population*0.05;
            year++;
            System.out.printf("Year %d: %d%n", year, population);
            if (population>200000) {
                System.out.printf("It will take: %d years to double", year);
                break;
            }
        }*/

        /// Problem 7
        /*int pin=1234, attempts=0;
        System.out.print("Enter the pin: ");
        int newpin=input.nextInt();

        while (attempts<4){
            if (newpin==pin) {
                System.out.print("Access Granted");
                break;
            }else {
                System.out.print("Try again:");
                attempts++;
                newpin=input.nextInt();
                if (attempts==3) {
                    System.out.print("Account locked");
                    break;
                }
            }
        }*/

        /// Problem 6
        /*System.out.print("Enter the weight (in kg): ");
        double weight=input.nextDouble();
        if (weight<0) {
            System.out.print("Make sure you entered the right weight");
        } else {
            if (weight<=2){
                System.out.print("Shipping cost: $5.00");
            }
            else if (weight>2 && weight<=10){
                System.out.print("Shipping cost: $10.00");
            }
            else if (weight>10) {
                System.out.printf("Shipping cost: $ %.2f", (10+(weight-10)*2));
            }
        }*/

        /// Problem 5
        /*int year=input.nextInt();
        if(year%4==0 && year%100!=0 || year%400==0) {
            System.out.print("Leap Year");
        } else System.out.print("Not a Leap Year");*/

        /// Problem 4
        /*System.out.print("Enter the age: ");
        int age=input.nextInt();
        if (age<0) {
            System.out.print("Please enter positive number");
        }else {
            if (age<13) {
                System.out.print("Ticket price is $7");
            }
            else if (age<18) {
                System.out.print("Ticket price is $10");
            }
            else if (age<65) {
                System.out.print("Ticket price is $15");
            }
            else if (age>64) {
                System.out.print("Ticket price is $10");
            }
        }*/

        /// Problem 3
        /*System.out.print("Enter the seconds: ");
        int seconds=input.nextInt();

        int hours=seconds/3600;
        int minutes=(seconds%3600)/60;
        int tseconds=(seconds%60);
        System.out.printf("%d hours, %d minutes, %d seconds %n", hours, minutes, tseconds);*/

        /// Problem 2
        /*double fuelP100KM=8.5, priceFuel=12500;
        int distance;
        System.out.print("Enter the distance: ");
        distance=input.nextInt();
        double total=((distance)/(100))*fuelP100KM*priceFuel;
        double fuel=(distance)/(100)*fuelP100KM;
        System.out.printf("Distance: %d%nFuel needed: %.2f%nTotal cost: %,.2f UZS", distance, fuel, total);*/

        /// Problem 1
        /*double capPrice=4.50, mufPrice=3.00;
        System.out.print("Enter the quantity of cappuccinos (first) and muffins (second): ");
        int cappuccino=input.nextInt(), muffins=input.nextInt();
        double total=((cappuccino*capPrice) + (muffins*mufPrice))*1.08+5;
        System.out.printf("Grand Total: $%.2f", total);*/
    }
}