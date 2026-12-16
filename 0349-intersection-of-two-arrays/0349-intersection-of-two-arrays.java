class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set1=new HashSet<>();
        for(int x:nums1){
            set1.add(x);
        }
        HashSet<Integer> result=new HashSet<>();
        for(int y:nums2){
            if(set1.contains(y))
            result.add(y);
        }
        int[] arr=new int[result.size()];
        int i=0;
        for(int z:result){
            arr[i]=z;
            i++;
        }
        return arr;
    }
}