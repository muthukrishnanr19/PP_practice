package PP_practice.easy_medium;

import java.util.HashMap;

public class twosum {
    public static void main(String[] args) {

        int[] arr ={2,7,11,15};
        int target=13;
        HashMap<Integer,Integer> map=new HashMap<>();

        for (int i = 0; i < arr.length; i++) {

            int ans=target-arr[i];

            if (map.containsKey(ans)) {
                System.out.println(map.get(ans)+""+i);
            }

            map.put(arr[i], i);
            
        }

    }
}
