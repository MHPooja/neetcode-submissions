class Solution {
    public boolean isPalindrome(String s) {
    int l=0;
    int n=s.length()-1;
    while(l<n){
        while(l<n && !Character.isLetterOrDigit(s.charAt(l)))
        l++;
        while(l<n && !Character.isLetterOrDigit(s.charAt(n)))
        n--;
        if(l>=n)
        break;
        if(Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(n)))
        return false;
        l++;
        n--;
    }
    return true;
    }
}

