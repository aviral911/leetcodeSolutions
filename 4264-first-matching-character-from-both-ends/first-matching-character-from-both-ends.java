class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        char [] a=s.toCharArray();
       //  s= s.toCharArray();
        int i=0;
        int j= s.length()-1;
        while(i<=j){
       if(a[i++]==a[j--]){
        return i-1;
       }
       }
       return -1;

    }
}