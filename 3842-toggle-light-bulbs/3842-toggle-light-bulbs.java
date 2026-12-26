class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        List<Integer> list = new ArrayList<>();

        for(int i = 0; i < bulbs.size(); i++){
            int n = bulbs.get(i);
        
            if(list.contains(n)){
                list.remove(Integer.valueOf(n));
            }else {
                list.add(n);
            }
        }

        Collections.sort(list);

        return list;
    }
}