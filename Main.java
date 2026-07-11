import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("      CURRENCY CONVERTER");
        System.out.println("=================================");

        System.out.println("Choose Base Currency");
        System.out.println("1. INR");
        System.out.println("2. USD");
        System.out.println("3. EUR");
        System.out.println("4. GBP");

        System.out.print("Enter Base Currency: ");
        int base = sc.nextInt();

        System.out.println();

        System.out.println("Choose Target Currency");
        System.out.println("1. INR");
        System.out.println("2. USD");
        System.out.println("3. EUR");
        System.out.println("4. GBP");

        System.out.print("Enter Target Currency: ");
        int target = sc.nextInt();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        double convertedAmount = 0;

        if(base == target)
            convertedAmount = amount;
        else if(base == 1 && target == 2)
            convertedAmount = amount * 0.012;
        else if(base == 1 && target == 3)
            convertedAmount = amount * 0.010;
        else if(base == 1 && target == 4)
            convertedAmount = amount * 0.0087;
        else if(base == 2 && target == 1)
            convertedAmount = amount * 83.50;
        else if(base == 2 && target == 3)
            convertedAmount = amount * 0.85;
        else if(base == 2 && target == 4)
            convertedAmount = amount * 0.73;
        else if(base == 3 && target == 1)
            convertedAmount = amount * 98.20;
        else if(base == 3 && target == 2)
            convertedAmount = amount * 1.18;
        else if(base == 3 && target == 4)
            convertedAmount = amount * 0.86;
        else if(base == 4 && target == 1)
            convertedAmount = amount * 114.00;
        else if(base == 4 && target == 2)
            convertedAmount = amount * 1.37;
        else if(base == 4 && target == 3)
            convertedAmount = amount * 1.16;

        System.out.println("\nRESULT");
        System.out.printf("%.2f %s = %.2f %s%n",
                amount,
                getCurrencyName(base),
                convertedAmount,
                getCurrencyName(target));

        sc.close();
    }

    public static String getCurrencyName(int choice) {
        switch(choice) {
            case 1: return "INR";
            case 2: return "USD";
            case 3: return "EUR";
            case 4: return "GBP";
            default: return "Unknown";
        }
    }
}