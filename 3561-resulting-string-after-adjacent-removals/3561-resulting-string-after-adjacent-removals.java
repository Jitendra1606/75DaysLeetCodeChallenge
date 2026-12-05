class Solution {
    public String resultingString(String s) {
        int n = s.length();

        Stack<Character> st = new Stack<>();
        st.push(s.charAt(0));

        for(int i = 1 ; i < n ; i++){
            char ch = s.charAt(i);

            if(!st.isEmpty() && (Math.abs(st.peek() - ch) == 1 || Math.abs(st.peek() - ch) == 25)){
                st.pop();
            }
            else{
                st.push(ch);
            }
        }

        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}