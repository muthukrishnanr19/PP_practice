package PP_practice.easy;

public class poweroftwo {
    public static void main(String[] args) {
        int a=12;
        if(0<a && (a & (a-1) )==0){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }
    }
}
