import java.util.Scanner;

public class SumOfDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int SumOfDigit =  0;
        int Original_n = n;
        while(n>0){
            SumOfDigit += n % 10;
            n = n / 10;

        }
        System.out.println("Sum Of Digit in" + "Original in" + "n" + "=" + "sum of digit");
    }
}
