class Solution{
    public static boolean isAnagram(String t, String s){
        if(t.length() != s.length()) return false;

        char[] T = t.toCharArray();
        char[] S = s.toCharArray();

        Arrays.sort(T);
        Arrays.sort(S);

        return Arrays.equals(T,S);

    }
}