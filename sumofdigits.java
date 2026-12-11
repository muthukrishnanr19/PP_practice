package PP_practice;

public class sumofdigits {
    public static void main(String[] args) {
        int a =789;
        int result=0;
        while (a!=0) {
            int temp=a%10;
            result+=temp;
            a/=10;
        }
        System.out.println(result);
    }
}
