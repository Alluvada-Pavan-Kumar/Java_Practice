package forloops;

public class Odd {
 int sum;
 int r;
 int num=153;
 int original=num;

          //153 → 1³ + 5³ + 3³ = 153
          public void angstram() {
        	  for(; num>0; num/=10) {
        		   r=num%10;
        		   sum+=r*r*r;
        	  }
        	  if(original==sum) {
        		  System.out.println("Angstram number");
        	  }
        	  else {
        		  System.out.println("not a Angstram number");
        	  }

          }

	public static void main(String[] args) {
		Odd o=new Odd();
		o.angstram();
	}

}
