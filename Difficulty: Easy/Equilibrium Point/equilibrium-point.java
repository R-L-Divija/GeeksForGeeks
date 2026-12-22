class Solution {
    public static int findEquilibrium(int arr[]) {
        // code here
        int total = 0;
        for (int x : arr) {
            total += x;
        }
        
        int leftSum = 0;
        for (int i = 0; i < arr.length; i++) {
            total -= arr[i];
            
            if (leftSum == total) {
                return i;
            }
            
            leftSum += arr[i];
        }
        
        return -1;
    }
}