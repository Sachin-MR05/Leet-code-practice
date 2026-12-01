class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        // int count = 0;
        // int i =0;
        // while(count< n){
        //     i++;
        //     if(i%a ==0||i%b==0||i%c==0) count++;
        // }
        // return i;

        long low = 0;
        long high = 2_000_000_000L;

        long ac = lcm(a,c);
        long ab = lcm(a,b);
        long bc = lcm(b,c);
        long abc = lcm(ab,c);

        while(low < high){
            long mid = low + (high - low)/2;

            long uglyCount = (mid / a) + (mid / b) + (mid /c) -
                            (mid / ab) - (mid / bc) - (mid / ac) +
                            (mid / abc);

            if(uglyCount >= n){
                high = mid;
            }
            else low = mid + 1;
        }

        return (int) low;
    }


    private long gcd(long x , long y){
        while(y !=0){
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }
    private long lcm(long x, long y){
        return (x/gcd(x,y))*y;
    }
}