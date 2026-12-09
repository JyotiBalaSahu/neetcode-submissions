class Solution {
    public boolean isAnagram(String s, String t) {
        //valid Anagram
        // Use key value so map
        //Map<char, integer>
        int[] counter=new int[26];
        if(s.length()!=t.length()) return false;
        for(int i=0;i<s.length();i++){
            counter[s.charAt(i)-'a']++;
            counter[t.charAt(i)-'a']--;
        }
        for(int j=0;j<26;j++){
            if(counter[j]!=0) return false;
        }
        return true;
        
    }
}
