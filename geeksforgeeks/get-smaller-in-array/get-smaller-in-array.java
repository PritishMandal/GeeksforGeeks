class Solution {
    public ArrayList<Integer> getSmaller(int arr[], int target) {
          
           ArrayList<Integer> result = new ArrayList<>();
        for(int i = 0 ; i<arr.length;i++){
            
            if(arr[i]<target){
                
               result.add(arr[i]);
            }
             
        }
         return result;
        
    }
}