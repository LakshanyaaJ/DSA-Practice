class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> res = new ArrayList<>();

        int i =0 ,j = arr.length-1;

        while(j-i >=k){
            if(Math.abs(arr[i]-x)<=Math.abs(arr[j]-x)) j--;
            else i++;
        }

        for(int z =i;z<=j;z++){
            res.add(arr[z]);
        }
        return res;
    }
}