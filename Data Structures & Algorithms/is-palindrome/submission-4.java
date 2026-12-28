class Solution {
    public boolean isPalindrome(String s) {
        int start = 0;
        int end = s.length()-1;

        while(start < end){
            while(start < end && !Character.isLetterOrDigit(s.charAt(start))){
                start++;
            }
            while(start < end && !Character.isLetterOrDigit(s.charAt(end))){
                end--;
            }
            char leftChar = s.charAt(start);
            char rightChar = s.charAt(end);
            if(Character.toLowerCase(leftChar)!= Character.toLowerCase(rightChar)){
                return false;
            }
            
            start++;
            end--;
            

        }
        return true;
       
    }
}