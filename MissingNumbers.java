

import java.util.ArrayList;
import java.util.Collections;

public class MissingNumbers {

	public static void main(String[] args) {
		
		ArrayList<Integer> a1 = new ArrayList<>();
		
		a1.add(1);
		a1.add(2);
		a1.add(3);
		a1.add(5);
		a1.add(6);
		a1.add(7);
		a1.add(9);
		
		System.out.println("ArrayList :"+ a1);
		
		int min = Collections.min(a1);
		int max = Collections.max(a1);
		
	
		
		for(int i=min;i<=max;i++) {
			if(!a1.contains(i)){
				System.out.println(i);
				
			}
			
		}
		

	}

}
