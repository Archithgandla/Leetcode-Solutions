class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        
        int[] left = new int[s.length()],right = new int[s.length()];
        int i = 0,j = 0;

        Arrays.fill(left,-1);
        Arrays.fill(right,-1);

        while(i<s.length() && j<t.length()){

            if(s.charAt(i) != t.charAt(j)){
                j+=1;
                continue;
            }

            left[i] = j;
            i+=1;
            j+=1;
        }

        i = s.length()-1;j = t.length()-1;

        while(i>=0 && j>=0){

            if(s.charAt(i) != t.charAt(j)){
                j-=1;
                continue;
            }

            right[i] = j;
            i-=1;
            j-=1;
        }

        // System.out.println(Arrays.toString(left));
        // System.out.println(Arrays.toString(right));

        for(int k=0;k<s.length();k++){

            if((k>0 && left[k-1] == -1) || (k<s.length()-1 && right[k+1] == -1))
                continue;

            int l = k>0 ? left[k-1] : -1;
            int r = k<s.length()-1 ? right[k+1]: t.length();

            // System.out.println(k+" "+r+" "+l);

            if(r-l>=2)
                return true;
        }

        return false;
    }
}


