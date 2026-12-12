class Solution {
    public int calculate(String s) {
        if (s==null || s.isEmpty()) {
            return 0;
        }
        int ans = 0;
        int curr = 0;
        char op = '+';
        Stack<Integer> st = new Stack<Integer>();
        for(int i=0; i<s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                curr = curr*10 + (s.charAt(i)-'0');
            }if (!Character.isDigit(s.charAt(i)) && s.charAt(i) != ' ' || i==s.length()-1) {
                if (op == '+') {
                    st.push(curr);
                } else if (op=='-'){
                    st.push(-curr);
                } else if (op== '*'){
                    st.push(st.pop() * curr);
                } else if (op== '/'){
                    st.push(st.pop() / curr);
                }
                op=s.charAt(i);
                curr = 0;
            }
        }
        while(!st.isEmpty()){
            ans = ans+ st.pop();
        }
        return ans;
    }
}