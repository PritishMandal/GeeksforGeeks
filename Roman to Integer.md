## 01. Roman to Integer

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/roman-number-to-integer3201/1)

### Problem Description

**Task:** Given a string s in Roman number format, your task is to convert it to an integer. Various symbols and their values are given below.Note: I = 1, V = 5, X = 10, L = 50, C = 100, D = 500, M = 1000Examples:Input: s = "IX"

#### Examples

##### Example 1

- **Output:**
```text
40Explanation: XL is a Roman symbol which represents 50 – 10 = 40.Input: s = "MCMIV"Output: 1904Explanation: M is 1000, CM is 1000 – 100 = 900, and IV is 4. So we have total as 1000 + 900 + 4 = 1904.
```

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n)
- **Expected Auxiliary Space Complexity:** O(1)

### Accepted Solutions (1)

#### Solution 1 (Java)

- **Submitted:** 2026-11-29 23:30:04
- **Status:** Correct
- **Marks:** 2

```java
class Solution {
    public int romanToInteger(String s) {
        int ans = 0;

        for (int i = 0; i < s.length(); i++) {
            int curr = value(s.charAt(i));

            if (i + 1 < s.length() && curr < value(s.charAt(i + 1))) {
                ans -= curr;
            } else {
                ans += curr;
            }
        }

        return ans;
    }

    int value(char ch) {
        switch (ch) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }
}
```

*Generated on: 11/29/2026, 11:32:06 PM*