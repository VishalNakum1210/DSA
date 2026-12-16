class Solution {
    public int sum(int num){
        if(num <= 0){
            return 0;
        }
        return (num%10) + sum(num/10);
    }
    public int addDigits(int num) {
        while(num / 10 != 0){
            num = sum(num);
        }
        return num;
    }
}