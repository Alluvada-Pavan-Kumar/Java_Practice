package forloops;

public class Prime {
	       public void result() {
	    	   int num=10;
	    	   int count=0;
	    	   for(int i=1;i<=num;i++) {
	    		   if(num%i==0) {
	    			   count++;   
	    		   }
	    	   }
	    	   if(count==2) {
	    		   System.out.println("prime number");
	    	   }
	    	   else {
	    		   System.out.println("not prime number");
	    	   }
	       }
	       public void factors() {
	    	    int num = 9;

	    	    System.out.print("Factors of " + num + " = ");

	    	    for (int i = 1; i <= num; i++) {
	    	        if (num % i == 0) {
	    	            System.out.print(i + " ");
	    	        }
	    	    }
	    	}
	       
	       public void factorial() {
	    	   int num=5;
	    	   int fact=1;
	    	   for( int i=1;i<=num;i++) {
	    		   fact*=i;
	    		   System.out.println(i+" iteration  factorial is :"+fact+" ");
	    	   }
	  System.out.println( "factorial of a "+num+" = "+fact);	   
  
	       }
	public static void main(String[] args) {
		Prime p=new Prime() ;
//		p.result();
//		p.factors();
		p.factorial();

		}

	}

