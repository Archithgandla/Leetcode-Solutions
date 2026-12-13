class Solution {
    public String replaceDigits(String s) {
        
        StringBuilder str = new StringBuilder("");

        for(char c:s.toCharArray()){
            if(c>='a' && c<='z'){
                str.append(c);
                continue;
            }
            char temp = str.charAt(str.length()-1);
            int num = (int)(c-'0');

            str.append((char)(temp+num));
        }

        return str.toString();


    }
}









