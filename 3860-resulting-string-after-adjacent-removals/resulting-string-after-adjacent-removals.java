class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        int n = s.length();
        if(n == 0 || n == 1){
            return s;
        }
        stack.push(s.charAt(0));
        for(int i=1;i<n;i++){
            if(stack.isEmpty()){
                stack.push(s.charAt(i));
            }else{
                if(stack.peek() == s.charAt(i) - 1 || stack.peek() == s.charAt(i) + 1 || (stack.peek() == 'a' && s.charAt(i) == 'z') || (stack.peek() == 'z' && s.charAt(i) == 'a')){
                    stack.pop();
                }else{
                    stack.push(s.charAt(i));
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for(Character ch : stack){
            sb.append(ch);
        }
        String result = sb.toString();

        return result;
    }
}