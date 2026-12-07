
class Solution {
    public int reverse(int x) {

        int INT_MIN = -2147483648;
        int INT_MAX = 2147483647;

        int sign = (x < 0) ? -1 : 1;

        x = Math.abs(x);

        int rev = 0;

        while (x != 0) {

            int digit = x % 10;
            x = x / 10;

            // Check overflow
            if (rev > (INT_MAX - digit) / 10) {
                return 0;
            }

            rev = rev * 10 + digit;
        }

        return sign * rev;
    }
}
