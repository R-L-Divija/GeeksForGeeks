int isPalindrome(int n) {
    // code here
    int org=n;
    int rev=0;
  
    while(n!=0){
        rev=rev*10+n%10;
        n/=10;
    }
    return org==rev;
}