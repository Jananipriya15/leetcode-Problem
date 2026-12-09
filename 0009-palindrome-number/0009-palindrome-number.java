class Solution {
    public boolean isPalindrome(int x) {
        int num=x;
        int reverse=0;
        int digit;
        while(x>0)
        {
            digit=x%10;
            reverse=reverse*10+digit;
            x/=10;
        }
        return num==reverse;
        
    }
}