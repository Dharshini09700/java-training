import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] nums = new int[4];
        for (int i = 0; i < 4; i++) {
            nums[i] = sc.nextInt();
        }
        Arrays.sort(nums);
        long leftProduct = (long) nums[0] * nums[3];
        long rightProduct = (long) nums[1] * nums[2];
        if (leftProduct == rightProduct) {
            System.out.println("Possible");
        } else {
            System.out.println("Impossible");
        }
    }
}
