class Solution {
    public int countBalls(int lowLimit, int highLimit) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=lowLimit;i<=highLimit;i++){
            int check = i;
            int sum = 0;
            while(check > 0){
                sum += check % 10;
                check /= 10;
            }
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        int max = Integer.MIN_VALUE;
        for(int num : map.values()){
            max = Math.max(max,num);
        }
        return max;
    }
}