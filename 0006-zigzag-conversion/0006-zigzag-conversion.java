class Solution {
    public String convert(String s, int numRows) {
        if(numRows == 1) return s;
        StringBuilder str = new StringBuilder();
        int cycleLen = 2 * (numRows - 1);
        for(int i=0; i<numRows; i++){
            for(int j=i; j<s.length(); j+=cycleLen){
                str.append(s.charAt(j));
                if(i > 0 && i < numRows - 1 && j + cycleLen - (2*i) < s.length()){
                    str.append(s.charAt(j + cycleLen - (2 * i)));
                }
            }
        }
        return str.toString();
    }
}