class Solution {
    List<String> res = new ArrayList<>();
    String[] map = {
        "",
        "",
        "abc",
        "def",
        "ghi",
        "jkl",
        "mno",
        "pqrs",
        "tuv",
        "wxyz"
    };

    public List<String> letterCombinations(String digits) {
        get(digits, 0, "");
        return res;
    }
    public void get(String s, int i, String c){
        if(s.length() == i){
            res.add(c);
            return;
        }
        String temp = map[s.charAt(i) - '0'];
        for(int j = 0; j < temp.length(); j++){
            get(s, i+1, c+temp.charAt(j));
        }
    }
}