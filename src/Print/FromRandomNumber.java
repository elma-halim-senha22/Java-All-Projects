package Print;

import java.util.Random;
public class FromRandomNumber {
    public static void main(String[] args){
        Random X = new Random();

        int x = X.nextInt(10)+1;
        System.out.println(x);

        float y = X.nextFloat(10)+1;
        System.out.println(y);

        boolean z = X.nextBoolean();
        System.out.println(z);

    }
}
