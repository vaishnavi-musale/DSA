class Solution {
    public String capitalizeTitle(String title) {
        String arr[] = title.split(" ");
        for(int i = 0; i < arr.length; i++){
            String str = arr[i];
            if(str.length() <= 2){
                arr[i] = str.toLowerCase();
            }
            else{
                str = str.toLowerCase();
                arr[i] = Character.toUpperCase(str.charAt(0)) + str.substring(1, str.length());
            }
        }
        String ans = "";
        for(int i = 0; i < arr.length; i++){
            ans = ans + arr[i] + " ";
        }
        return ans.trim();
    }
}