package Print;

import java.util.Scanner;
public class FromUserTaken {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        System.out.print("Enter the Value = ");
        int x = input.nextInt();
        System.out.println(x);

        Scanner input2 = new Scanner(System.in);
        System.out.print("Enter the Value = ");
        double y = input2.nextFloat();
        System.out.println(y);

        Scanner input3 = new Scanner(System.in);
        System.out.print("Enter the Value = ");
        boolean z = input3.nextBoolean();
        System.out.println(z);
    }
}
