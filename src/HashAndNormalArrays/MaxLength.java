
// 3411
package HashAndNormalArrays;
// 维护滑动窗口子数组，固定左端点i，同时向右扩展右端点j
// 直接枚举+剪枝上界

public class MaxLength{
   public int maxLength(int[] nums) {

    if (nums==null) return -1;
    if (nums.length==1) return 1;
    int n=nums.length;
    // 维护一个滑动窗口，计算维护这个窗口之内两个参数

    int len=1,max=1;
    int lcm=nums[0],gcd=nums[0];

    for (int num:nums){
        if (num%gcd==0&&lcm%n==0) len++;
    }


    // 抄一遍标准答案的解法：
    // int n=nums.length();
    int maxVal=0;
    long allLcm=1L;


    for (int x:nums){
        if(x>maxVal) maxVal=x;
        allLcm=lcm(allLcm,x);
    }

    long maxProd=allLcm *maxVal;
    int ans=0;

    for (int i=0;i<n;i++){
        long prod=1L;
        long g=0L;
        long l=1L;

        for (int j=i;j<n;j++){
            long x=nums[j];
            if (prod>maxProd/x) break;
            prod*=x;
            g=gcd(g,x);
            l=lcm(l,x);
            if (prod ==g*l) ans= Math.max(ans,j-i+1);
            }     
        }
        return ans;
    }

    private long gcd(long a, long b){
        // 计算两个给定long形式数组的最大公因数
        while(b!=0L){
            long tmp=a%b;
            a=b;
            b=tmp;
        }
        return a;
    }


    private long lcm(long a, long b){
        // 计算俩个long数值的最小公倍数
        if(a==0L||b==0L) return 0L;
        return (a/gcd(a,b))*b;
    }

    // 数值的乘积上界：任何合法子数组的
  
    }


