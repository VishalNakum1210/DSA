class Solution {
    public String cas(String s){
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < s.length(); i++){
            int count = 1;
            while(i < s.length()-1 && s.charAt(i) == s.charAt(i+1)){
                    count++;
                    System.out.println(count);
                    i++;
                }
            sb.append(count);
            sb.append(s.charAt(i));
        }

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
            System.out.println(value);
        }
        return value;
    }
}