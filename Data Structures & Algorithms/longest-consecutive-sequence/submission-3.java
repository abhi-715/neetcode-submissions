class Solution {
    public int longestConsecutive(int[] nums) {
        //The elements do not have to be consecutive in the original array.
        //A consecutive sequence is a sequence of elements in which each element is exactly 1 greater than the previous element.

        Set<Integer> numSet = new HashSet<>();
        for( int num : nums){
            numSet.add(num);
        }

        int max = 0;

        for( int num: numSet){
            int currentLength = 0;
            if(!numSet.contains(num-1)){
                currentLength = 1;
                while(numSet.contains(num+1)){
                    currentLength++;
                    num++;
                }
            }
            max = Math.max(max,currentLength );
        }
        return max;
    }
}
