package PP_practice.easy;

public class GCD_LCM {
    public static void main(String[] args) {
        int num1=12;
        int num2=18;
        int a=num1;
        int b=num2;
        while (num2!=0) {
            int temp=num1%num2;
            num1=num2;
            num2=temp;
        }
        int gcd=num1;

        int lcm=(a/gcd)*b;

        System.out.println(gcd);
        System.out.println(lcm);
    }
}
