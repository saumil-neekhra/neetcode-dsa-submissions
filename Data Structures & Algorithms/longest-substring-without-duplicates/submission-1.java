class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0, r= 0, max = 0;
        Map<Character, Integer> map = new HashMap<>();

        while(r<s.length()){
            while(map.containsKey(s.charAt(r)) && map.get(s.charAt(r))>=1){
                map.put(s.charAt(l), map.get(s.charAt(l)) - 1);
                l++;
            }
            map.put(s.charAt(r), map.getOrDefault(s.charAt(r), 0) + 1);

            max = Math.max(max, r-l+1);

            r++;

        }

        return max;
    }
}
