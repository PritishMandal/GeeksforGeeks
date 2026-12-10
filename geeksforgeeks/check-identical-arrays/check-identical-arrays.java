class Solution {
    public boolean checkIdentical(int a[], int b[]) {

             if(a.length != b.length) {
                 return false;// according to condition  agr array size nhi mila same to if ke condition main jayega hi nhi
             }

             for(int i = 0; i < a.length; i++) {

                 if(a[i] != b[i]) {
                     return false;
                 }
             }

             return true;
        
    }
}