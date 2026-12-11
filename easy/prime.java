package PP_practice.easy;

public class prime {
    public static void main(String[] args) {
        int num=3;
        Boolean res=true;

        if(num<=1){
            res=false;
        }
        for(int i=2;i*i<=num;i++){
            if (num%i==0) {
                res=false;
                break;
            }
        }

        System.out.println(res);
    }
}
