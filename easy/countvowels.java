package PP_practice.easy;

public class countvowels {
    public static void main(String[] args) {
        String mk="muthu";
        int count=0;

        for(int i=0;i<=mk.length()-1;i++){

            if("aeiou".indexOf(mk.charAt(i))!=-1){
                count++;
            }
        }
        System.out.println(count);

    }
}
