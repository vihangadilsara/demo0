import java.util.*;
class CollatzSequence{
	public static void main(String args[]){
		Scanner input = new Scanner(System.in);
	    
		System.out.print("Enter a starting number:");
		int num = input.nextInt();
		int step=0;
		while(num > 1){
		
        if(num%2==0){
			 num=num/2;
			 System.out.print(">"+num);
			 System.out.print("\t");
			 
		}else{
			  num=(num*3)+1;			 			
           System.out.print(">"+num);
           System.out.print("\t");
		}
          
          step++;   
	  }
	   System.out.println("\n");
	    System.out.println("Steps taken:"+step);
		
	}
}
