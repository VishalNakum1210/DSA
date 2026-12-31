class Solution {
    List<String> res = new ArrayList<>();
    Map<Character, String> map = new HashMap<>(Map.of(
        '2', "abc",
        '3', "def",
        '4', "ghi",
        '5', "jkl",
        '6', "mno",
        '7', "pqrs",
        '8', "tuv",
        '9', "wxyz"
    ));
    public List<String> letterCombinations(String digits) {
        get(digits, 0, "");
        return res;
    }
    public void get(String s, int i, String c){
        if(s.length() == i){
            res.add(c);
            return;
        }
        String temp = map.get(s.charAt(i));
        System.out.println(temp);
        for(int j = 0; j < temp.length(); j++){
            get(s, i+1, c+temp.charAt(j));
        }
    }
}