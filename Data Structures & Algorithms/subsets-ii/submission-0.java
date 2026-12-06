class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        ArrayList<List<Integer>> list1 = new ArrayList<>();
        ArrayList<Integer>list=new ArrayList<>();
        recurse(0,nums.length,nums,list,list1);
        return list1;
    }
    private void recurse(int i,int n,int[]arr,ArrayList<Integer>list,ArrayList<List<Integer>> list1){
        if(i==n){
            boolean flag=false;
            for(List<Integer> candidate: list1){
                if(areListsEqualIgnoreOrder(candidate,new ArrayList<>(list))){
                    flag=true;
                    break;
                }
            }
            if(!flag){
            list1.add(new ArrayList<>(list));
            }
            return;
        }
        list.add(arr[i]);
        recurse(i+1,n,arr,list,list1);
        list.removeLast();
        recurse(i+1,n,arr,list,list1);
    }
    public static <T> boolean areListsEqualIgnoreOrder(List<T> list1, List<T> list2) {
        if (list1 == list2) {
            return true;
        }
        if (list1 == null || list2 == null || list1.size() != list2.size()) {
            return false;
        }
        Map<T, Integer> freqMap = new HashMap<>();
        for (T item : list1) {
            freqMap.put(item, freqMap.getOrDefault(item, 0) + 1);
        }
        for (T item : list2) {
            Integer count = freqMap.get(item);
            if (count == null || count == 0) {
                return false;
            }
            if (count == 1) {
                freqMap.remove(item);
            } else {
                freqMap.put(item, count - 1);
            }
        }
        return freqMap.isEmpty();
    }
}
