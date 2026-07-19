import java.util.*;
public class bsdivision {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the dividend: ");
        int dividend = sc.nextInt();
        System.out.print("Enter the divisor: ");
        int divisor = sc.nextInt();

        if (divisor == 0) {
            System.out.println("Error: Division by zero is not allowed.");
            return;
        }

        int sign = 1;
        if ((dividend < 0 && divisor > 0) || (dividend > 0 && divisor < 0)) {
            sign = -1;
        }
        long n1=Math.abs((long) dividend);
        long n2=Math.abs((long) divisor);
        long left=0,right=n1,ans=0;
        while(left<=right){
            long mid=left+(right-left)/2;
            if(mid*n2<=n1){
                ans=mid;
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        ans=ans*sign;
        System.out.println(ans);
    }
}