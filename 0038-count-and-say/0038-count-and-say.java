class Solution {
    public String cas(String s){
        char[] sa = s.toCharArray();
        StringBuilder sb = new StringBuilder();
        char curr = sa[0];
        int count = 0;
        for(char n : sa){
            if(curr == n) count++;
            else{
                sb.append(count);
                sb.append(curr);
                curr = n;
                count = 1;
            }
        }
        sb.append(count);
                sb.append(curr);
        return sb.toString();
    }
    public String countAndSay(int n) {
        if(n == 1){
            return "1";
        }
        String value = "1";

        while(n > 1){
            value = cas(value);
            n--;
        }
        return value;
    }
}