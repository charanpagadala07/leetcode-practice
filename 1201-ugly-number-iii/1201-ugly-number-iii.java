class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = 2000000000L;

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ca = lcm(c, a);

        while (low <= high) {
            long mid = low + (high - low) / 2;

            long abc = lcm(ab, c);

            long count = mid / a + mid / b + mid / c - mid / ab - mid / bc - mid / ca + mid / abc;

            if (count < n) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return (int) low;
    }

    long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}