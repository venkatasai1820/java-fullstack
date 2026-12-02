

public class Names {

	public static void main(String[] args) {
		
		String [] names = new String[5];
		//System.out.println(names);
		
		names[0] = "Gill";
		names[1] = "Virat";
		names[2] = "Dhoni";
		names[3] = "K L Rahul";
		names[4] = "Rohith";
		
		// for(int i=0;i<names.length;i++) {
		//	System.out.println(names[i]);
		//}
		
		for(String n:names) {
			if(n.contains("h")){
			System.out.println(n);
			}
		}

	}

}
