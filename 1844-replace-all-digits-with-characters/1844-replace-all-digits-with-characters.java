class Solution {
    char[] alphabet = {'a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z'};

    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();

        sb.append(s.charAt(0));
        for(int i = 1; i < n; i++){
            if(i % 2 != 0){
                char ch = shift(s.charAt(i-1), s.charAt(i));
                sb.append(ch);
            }else {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }

    char shift(char c, char x){
        int idx = c - 'a';
        int num = x - '0';
        return alphabet[idx + num];
    }
}