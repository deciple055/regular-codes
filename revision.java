public class revision {
    public static void main(String [] arg){
// so basically formula of fibonacci is F(n-1)+F(n-2)
// fibo series : 0 1,1,2,3,5,8,.........
// now we are going to apply the formula to find the nth term of fibonacci that we have made using a theorum , akara bazzi theorum 
int n=5; 
System.out.println(fibo(n));
    }
    public static int fibo(int a){
double x=Math.sqrt(5);
double pi1=Math.pow((1+x)/2,a);
double pi2=Math.pow((1-x)/2,a);
double f=(1/x)*(pi1)-(1/x*(pi2));

return (int)Math.round(f);
    }
}
