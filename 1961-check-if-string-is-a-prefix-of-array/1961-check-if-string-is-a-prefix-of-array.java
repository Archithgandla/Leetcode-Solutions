class Solution {
    public boolean isPrefixString(String s, String[] words) {

        int idx = 0;

        for(String str:words){

            for(char c:str.toCharArray()){                
                if(idx == s.length() || c != s.charAt(idx))
                    return false;
                
                idx+=1;
            }

            if(idx == s.length())
                return true;
        }

        return idx == s.length();
    }
}

