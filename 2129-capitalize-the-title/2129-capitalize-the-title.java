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
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < arr.length; i++){
            sb.append(arr[i]).append(" ");
        }
        return sb.toString().trim();
    }
}