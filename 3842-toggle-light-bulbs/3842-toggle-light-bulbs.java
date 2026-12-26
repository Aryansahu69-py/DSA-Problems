class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] arr = new boolean[101];
        List<Integer> list = new ArrayList<>();

        for( int bulb:bulbs){
            if(arr[bulb])  arr[bulb] = false ;
            else arr[bulb] = true ;
        
        }

        for(int i = 1 ; i<=100 ;i++){
            if (arr[i]) list.add(i) ;
        }

        return list;

    }
}