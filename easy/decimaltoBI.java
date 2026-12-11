package PP_practice.easy;

public class decimaltoBI {
    public static void main(String[] args) {
        String result="";
        int num=13;
        String ans="";


        for(int i =0;0<num;i++){
            result+=num%2;
            num/=2;
        }
        //not reversed
        System.out.println(result);
        for(int i=result.length()-1;0<=i;i--){
           ans+=result.charAt(i); 
        }
        //reversed
        System.out.println(ans);
    }
}
