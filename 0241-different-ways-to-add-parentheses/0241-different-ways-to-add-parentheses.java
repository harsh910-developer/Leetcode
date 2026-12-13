class Solution {
    public List<Integer> diffWaysToCompute(String expression) {
        List<Integer> result = new ArrayList<>();

        for(int i=0; i<expression.length(); i++){
            char ch  = expression.charAt(i);
            if(ch == '+' || ch == '-' || ch == '*'){
                List<Integer> leftResults = diffWaysToCompute(expression.substring(0, i));
                List<Integer> rightResults = diffWaysToCompute(expression.substring(i + 1));
                for(int left : leftResults){
                    for(int right : rightResults){
                        if(ch == '+'){
                            result.add(left + right);
                        }else if(ch == '-'){
                            result.add(left - right);
                        }else{
                            result.add(left * right);
                        }
                    }
                }
            }
        }
        if(result.isEmpty()){
            result.add(Integer.parseInt(expression));
        }
        return result;
    }
}