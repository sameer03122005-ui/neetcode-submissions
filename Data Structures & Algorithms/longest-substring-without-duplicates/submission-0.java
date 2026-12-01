class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        Set<Character> chars = new HashSet<>();

        int n = s.length();
        int l=0;
        int maxlen=0;

        for(int r=0;r<n;r++){
            
            while(chars.contains(s.charAt(r))){
                chars.remove(s.charAt(l));
                l++;
            }



            chars.add(s.charAt(r));
            maxlen = Math.max(maxlen,r-l+1);
        }

        return maxlen;
    }
}
