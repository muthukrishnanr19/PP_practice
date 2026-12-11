package PP_practice.easy;

public class pallindrome {
    public static void main(String[] args) {
        String mk ="muthu";
    int left=0;
    int right=mk.length()-1;
    Boolean result=true;
    while(left<right){
        if (mk.charAt(left)!=mk.charAt(right)) {
            result=false;
        }
        left++;
        right--;
    }
    System.out.println(result);
    }
}
