class Solution {
    public String removeKdigits(String num, int k) {
        
        if(k == num.length()) return "0";

        Stack<Integer> stack = new Stack<>();
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < num.length(); i++){
            int n = num.charAt(i) - '0';

            while(!stack.isEmpty() && stack.peek() > n && k > 0){
                stack.pop();
                k--;
            }

            stack.push(n);
        }

        while(!stack.isEmpty() && k > 0){
            stack.pop();
            k--;
        }

        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }

        sb.reverse();

        while(sb.length() != 0 && sb.charAt(0) == '0'){
            sb.deleteCharAt(0);
        }

        if(sb.length() == 0) return "0";
        
        return sb.toString();
    }
}