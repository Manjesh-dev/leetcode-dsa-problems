class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();

        if(s.length()%2 != 0){
            return false;
        }
        int c=0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '[') {
                st.push(s.charAt(i));
                c++;
            }
            if (!st.isEmpty()) {
                if (st.peek() == '(' && s.charAt(i) == ')') {
                    st.pop();
                } else if (st.peek() == '{' && s.charAt(i) == '}') {
                    st.pop();
                } else if (st.peek() == '[' && s.charAt(i) == ']'){
                    st.pop();
                }
            }
        }
        if(c != s.length()/2) return false;
        return st.isEmpty();
    }
}