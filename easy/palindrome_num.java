package PP_practice.easy;

public class palindrome_num {
    public static void main(String[] args) {
        int num=12321;
        int n1=num;
        int reversed=0;
        while (0<num) {
            int temp=num%10;
            reversed=(reversed*10)+temp;
            num/=10;
        }
        System.err.println(reversed);
        if (reversed==n1) {
            System.out.println("palli num");
        }
        else{
            System.out.println("not");
        }

    }
}
