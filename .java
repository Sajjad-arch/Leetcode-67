/* Given two binary strings a and b, return their sum as a binary string.

 

Example 1:

Input: a = "11", b = "1"
Output: "100"
Example 2:

Input: a = "1010", b = "1011"
Output: "10101" */



class Solution {
public:
    string addBinary(string a, string b) {

        string sum = "";
        long c = 0;
        

        int i = a.length() - 1;
        int j = b.length() - 1;

        while (i >= 0 || j >= 0 || c > 0) {

            long bit1 = 0;
            long bit2 = 0;

            if (i >= 0)
                bit1 = a[i] - 48; 
                // here 48 is used to convert value      into string
            if (j >= 0)
                bit2 = b[j] - 48;

            long T = bit1 + bit2 + c;

            sum = to_string(T % 2) + sum; // to move forward

            c = T / 2;

            i--;
            j--;
        }

        return sum;
    }
};
