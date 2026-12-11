package PP_practice.easy;

public class amstrong {
    public static void main(String[] args) {
      int num=153;
      int sum=0;
      while (num!=0) {
        int temp=num%10;
        sum+=Math.pow(temp, 3);
        num/=10;
      }
      System.out.println(sum);
      
    }
}
