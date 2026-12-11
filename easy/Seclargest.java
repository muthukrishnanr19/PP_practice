package PP_practice.easy;

public class Seclargest {
    public static void main(String[] args) {
        int [] arr={6,7,8,9,3,4};

        int largest=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        System.out.println(second);
        for (int i : arr) {
            
            if (largest<i) {
                second=largest;
                largest=i;
            }
            else if (i<largest && second<i) {
                second=i;
            }
        }
        System.out.println(second);
    }
}
