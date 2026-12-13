class Solution {
    public char shift(char ch, int x){
        return (char)(ch + x);
    }
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        for(int i=1; i<chars.length; i+=2){
            chars[i] = shift(chars[i-1], chars[i] - '0');
        }
        return new String(chars);
    }
}