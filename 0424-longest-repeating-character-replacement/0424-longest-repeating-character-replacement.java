class Solution {
    public int characterReplacement(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;
        int right = 0;
        int maxFreq = 0;
        int length = 0;
        
        while(right < s.length()){
            char ch = s.charAt(right);

            map.put(ch, map.getOrDefault(ch,0) + 1);
            maxFreq = Math.max(maxFreq, map.get(ch));
            
            if((right - left + 1) - maxFreq > k){
                char c = s.charAt(left);
                map.put(c, map.get(c) - 1);
                left ++;
            }

            length = Math.max(length, right - left + 1);

            right ++;
        }

        return length;

    }
}