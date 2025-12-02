package forloops;
//0 1 1 2 3 5 8 13 ...

public class Fibonacci {
                public void result() {
                	int a=0,b=1,c;
                	int num=10;
            		System.out.println(a +" \n"+b);

                	for(int i=3;i<=num;i++) {
                		c=a+b; 
                		System.out.println(c+" ");
                		a=b;
                		b=c;
                	}
                }
	public static void main(String[] args) {
		Fibonacci f=new Fibonacci();
		f.result();
	}
}
