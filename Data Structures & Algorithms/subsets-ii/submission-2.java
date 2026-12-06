class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        ArrayList<List<Integer>> list1 = new ArrayList<>();
        ArrayList<Integer>list=new ArrayList<>();
        Arrays.sort(nums);
        recurse(0,nums.length,nums,list,list1);
        HashSet<List<Integer>> set = new HashSet<>(list1);
        return new ArrayList<>(set);
    }
    private void recurse(int i,int n,int[]arr,ArrayList<Integer>list,ArrayList<List<Integer>> list1){
        if(i==n){
            list1.add(new ArrayList<>(list));
            return;
        }
        list.add(arr[i]);
        recurse(i+1,n,arr,list,list1);
        list.removeLast(); 
        int nextI = i+1;
        while(nextI<n && arr[i]==arr[nextI]){
            nextI++;
        }                               
        recurse(nextI,n,arr,list,list1);
    }
}
