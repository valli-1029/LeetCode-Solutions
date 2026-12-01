class Solution {
    public boolean canBeEqual(int[] target, int[] arr) {
        int a= target.length;
        int b= arr.length;
       if (a!= b){
        return false;
       } 
       Arrays.sort(target);
       Arrays.sort(arr);
       for(int i=0;i<a;i++){
        if(arr[i]!=target[i]){
            return false;
        }
       }
       return true;
      
    }
}