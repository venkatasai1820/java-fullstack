
public class MarketChange {

	public static void main(String[] args) {
		
		int amount = 43;
		int [] coins = {20,10,5,2,1};
		int count = 0;
		
		for(int coin : coins) {
			
			int number = amount /coin;
			
			count += number;
			
			amount = amount % coin;
			
			System.out.println(coin +":" + number);
		}
			System.out.println("minimum Coins and Cash :" + count);
	
		

	}

}
