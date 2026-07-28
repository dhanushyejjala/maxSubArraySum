import java.util.*;
class sequence{
    public static int getlen(int n){
        int len=1;
        while(n!=1){
            if(n%2==0){
                n=n/2;
            }
            else{
                n=3*n+1;
            }
            len++;
        }
        return len;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int l=Math.min(a,b);
        int r=Math.max(a,b);
        int res=0;
        while(l<=r){
            res=Math.max(res,getlen(l));
            l++;
        }
        System.out.println(a + " " + b + " " + res);
    }
}