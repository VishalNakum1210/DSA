class Solution {
    List<String> total = new ArrayList<>();
    public String findDifferentBinaryString(String[] nums) {
        get(nums.length, 0, "", nums);
        // for(String s : total){
        //     boolean is = false;
        //     for(String ss : nums){
        //         System.out.println(s + " " + ss);
        //         if(s == ss) is = true;
        //     }
        //     if(!is){
        //         return s;
        //     }
        // }
        return total.get(0);
    }
    public void get(int len, int curr, String s, String[] nums){
        if(curr == len){
            boolean is = false;
            for(String st : nums){
                if(st.equals(s)) is = true;
            }
            if(!is) total.add(s);
            return;
        }
        get(len, curr+1, s+"0", nums);
        get(len, curr+1, s+"1", nums);
    }
}