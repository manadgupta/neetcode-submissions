class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<Character>();
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='('||s.charAt(i)=='{'||s.charAt(i)=='['){
                st.push(s.charAt(i));
            } else {
                if(st.isEmpty()){
                    return false;
                }
                Character pop = st.peek();
                Character curr = s.charAt(i);
                if((curr==')' && pop=='(') || (curr=='}' && pop=='{') || (curr==']' && pop=='[') ) {
                    st.pop();
                } else {
                    return false;
                }
            }
        }
        return st.isEmpty();
    }
}