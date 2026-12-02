import java.util.Scanner;
public class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long n = sc.nextLong();
            if (n == 1) {
                System.out.println(1);
            } else if (n == 2 || n == 3) {
                System.out.println(n - 1);
            } else {
                System.out.println(n);
            }
        }
    }
}
