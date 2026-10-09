class Solution {
    public boolean isAnagram(String s, String t) {

        char[] T = t.toCharArray();
        char[] S = s.toCharArray();

        Arrays.sort(T);
        Arrays.sort(S);

         return Arrays.equals(T,S);
        
    }
}