class Solution {
    long ab , bc , ac ,abc;

    public long gcd(long a , long b){
        if(b==0){
            return a;
        }
        
        return gcd(b , a%b);
    }

    public long lcm(long a , long b){
        return (a / gcd(a,b)) * b;
    }

    public long countUglyNumber(long n , long a , long b , long c){
        long count = n/a + n/b + n/c;

        count -= n/ab;
        count -= n/ac;
        count -= n/bc;

        count += n/abc;

        return count;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        ab = lcm(a,b);
        bc = lcm(b,c);
        ac = lcm(a,c);
        abc = lcm(ab , c);

        long l = 1;
        long r = 2_000_000_000;

        long result = r;

        while(l<=r){
            long mid = l +(r-l)/2;
            if(countUglyNumber(mid,a,b,c)>=n){
                result = mid ;
                r = mid - 1;
            }else{
                l = mid + 1;
            }
        }

        return (int) result;
        
        
    }
}