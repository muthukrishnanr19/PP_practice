package PP_practice.easy;

public class reverseString {
    public static void main(String[] args) {
        String mk = "muthu";
        String resultString="";
        for(int i =mk.length()-1;0<=i;i--){
            resultString+=mk.charAt(i);
        }
        System.out.println(resultString);
    }
}
