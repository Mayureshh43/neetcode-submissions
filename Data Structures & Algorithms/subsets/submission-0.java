class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n=nums.length;
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<List<Integer>> list1 = new ArrayList<>();
        recurse(0,n,nums,list,list1);
        return list1;
    }
    public void recurse(int i,int n,int[]arr,ArrayList<Integer> list, ArrayList<List<Integer>>list1){
        if(i==n){
            list1.add(new ArrayList<>(list));
            return;
        }
        list.add(arr[i]);
        recurse(i+1,n,arr,list,list1);
        list.removeLast();
        recurse(i+1,n,arr,list,list1);
    }
}
