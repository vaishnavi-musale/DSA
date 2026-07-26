class Solution {
    public int[] replaceElements(int[] arr) {
        int max = arr[arr.length - 1];
        arr[arr.length - 1] = -1;
        int  i = arr.length - 2;
        
        while( i >= 0){
            int temp = arr[i];
            arr[i] = max;
            if(max < temp) max = temp;
            i--;
        }
        return arr;
    }
}