class Solution {
    public int maximumSum(int[] arr) {
        int ans = arr[0];
        int noDelete = arr[0];
        int oneDelete = Integer.MIN_VALUE ;
        for(int i=1;i<arr.length;i++){
            int prevNoDelete = noDelete ;
            noDelete = Math.max(noDelete+arr[i],arr[i]);
            int v ;
            if(oneDelete == Integer.MIN_VALUE) v = arr[i];
            else v = oneDelete + arr[i];

            oneDelete = Math.max(v,prevNoDelete);
            ans = Math.max(ans,Math.max(oneDelete,noDelete));
        }
        return ans ;
    }
}