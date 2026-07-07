import java.util.*;
class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        HashMap <Integer, String> map = new HashMap <> ();
        for(int i = 0; i < heights.length; i++){
            map.put(heights[i], names[i]);
        }
        Arrays.sort(heights);
        String ans[] = new String[heights.length];
        int i = heights.length - 1;
        for(int j = 0; j < ans.length; j++){
            ans[j] = map.get(heights[i]);
            i--;
        }
        return ans; 
    }
}