import java.util.*;
class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        HashSet <Character> set = new HashSet <> ();
        for(int i = 0; i < jewels.length(); i++){
            char ch = jewels.charAt(i);
            set.add(ch);
        }
        int count = 0;
        for(int j = 0; j < stones.length(); j++){
            char ch = stones.charAt(j);
            if (set.contains(ch)){
                count++;
            }
        }
        return count;
    }
}