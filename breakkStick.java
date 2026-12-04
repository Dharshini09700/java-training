import java.util.Scanner;
public class Main{
   public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long l = sc.nextLong();
            long k = sc.nextLong();

            if (l % k == 0) {
                System.out.println(0);
            } else {
                System.out.println(1);
            }
        }
	  }
}
