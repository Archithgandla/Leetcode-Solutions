class Solution {

    public int ceil(int num){
        return num%3 == 0?num/3:(num/3)+1;
    }

    public int minLights(int[] lights) {
        
        int idx = 0,ans = 0;

        while(idx<lights.length){
            if(lights[idx] == 0 || lights[idx] == -1){
                idx+=1;
                continue;
            }
            int range = lights[idx],temp = idx,top = Math.min(idx+range,lights.length-1);

            while(temp<lights.length && temp <= top){
                if(lights[temp] == 0)
                    lights[temp] = -1;
                else if(lights[temp]>0)
                    top = Math.max(top,temp+lights[temp]);
                temp+=1;
            }
            idx = temp;
        }

        // System.out.println(Arrays.toString(lights));
        idx = lights.length-1;

        while(idx >= 0){
            if(lights[idx] == 0 || lights[idx] == -1){
                idx-=1;
                continue;
            }
            int range = lights[idx],temp = idx,floor = Math.max(idx-range,0);
            
            // System.out.println("floor  : "+floor+" "+(range));

            while(temp >= 0 && temp >= floor){
                // System.out.println("floor  : "+floor+" "+(idx-range));
                if(lights[temp] == 0)
                    lights[temp] = -1;
                else if(lights[temp]>0)
                    floor = Math.min(floor,temp-lights[temp]);
                temp-=1;
            }
            idx = temp;
        }


        int temp = 0;
        idx = 0;
        // System.out.println(Arrays.toString(lights));

        while(idx<lights.length){

            if(lights[idx] == 0){
                temp+=1;
                idx+=1;
                continue;
            }
            ans+=ceil(temp);
            temp = 0;
            idx+=1;
        }
        // System.out.println(temp);

        ans+=ceil(temp);

        return ans;

    }
}

