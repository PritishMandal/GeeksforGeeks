class Solution {
    public int convertFive(int n) {

            if(n == 0) {
                return 5;
            }

            int result = 0;

            while(n > 0) {

                int digit = n % 10;

                if(digit == 0) {
                    digit = 5;
                }

                result = result * 10 + digit;

                n = n / 10;
            }

            int reverse = 0;

            while(result > 0) {
                int digit = result % 10;
                reverse = reverse * 10 + digit;
                result = result / 10;
            }

            return reverse;
        }
    
}