import java.util.Scanner;
class CurrencyCalculator

{
    public static void main(String[] args)
   { Scanner sc = new Scanner(System.in);

    for ( ; ; )
    {
        System.out.println("\n WELCOME USER /n");
        System.out.printf
        ("%-5s %-10s %-10s%n" , "SrNo", "Currency" , "Rate");
        
        System.out.printf
        ("%-5d %-10s %-10s%n" , 1, "AUD" , 57.42);
        System.out.printf
        ("%-5d %-10s %-10s%n" , 2, "RUB" , 1.085);
        System.out.printf
        ("%-5d %-10s %-10s%n" , 3, "GBP" , 118.298);
        System.out.printf
        ("%-5d %-10s %-10s%n" , 4, "KWD" , 288.107);
        System.out.printf
        ("%-5d %-10s %-10s%n" , 5, "JPY" , 0.593);
        System.out.printf
        ("%-5d %-10s %-10s%n" , 6, "BRL" , 16.14);
        System.out.printf
        ("%-5d %-10s %-10s%n" , 7, "OMR" , 229.08);
        System.out.printf
        ("%-5d %-10s %-10s%n" , 8, "IDR" , 0.0053);
        System.out.printf
        ("%-5d %-10s %-10s%n" , 9, "CAD" , 63.75);
        System.out.printf
        ("%-5d %-10s %-10s%n" , 10, "NZD" , 51.46);

        System.out.print("\n Enter the amount(INR) : ");
        double inr = sc.nextDouble();
        System.out.print("Enter the currency : ");
        int opt = sc.nextInt();
        double conv = 0 ;
        String curr = "?";

        if(opt ==1){
            conv = inr/57.42 ;
            curr = "AUD";
        }
        else if (opt ==2){
            conv = inr/1.085 ;
            curr = "RUB";

        }
        else if (opt == 3){
            conv = inr/118.298;
            curr = "GBP";

        }
        
        else if (opt == 4){
            conv = inr/288.107;
            curr = "KWD";

        }
        else if (opt == 5) {
            conv = inr/0.593;
            curr = "JPY";

        }
        else if (opt == 6) {
            conv = inr/16.14;
            curr = "BRL";

        }
        else if (opt == 7){
            conv = inr/229.08;
            curr = "OMR";

        }
        else if (opt == 8){
            conv = inr/0.0053;
            curr = "IDR";

        }
        else if (opt == 9) {
            conv = inr/63.75;
            curr = "CAD";
        }
        else if (opt == 10){
            conv = inr/51.46;
            curr = "NZD";

        }
        else {
            System.out.println("INVALID Currnecy");
            continue;
        }
        System.out.printf
        ("%n%.2f INR == %.2f %s%n" , inr, conv,curr);
        




        
        

    }
}}