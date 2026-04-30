public class Switches{
	public static void main(String[] args){
		int day = 6;
		
		switch(day){
			case 1:
				System.out.println("Today is saturday");
				break;
			case 2:
				System.out.println("Today is sunday");
				break;
			case 3:
				System.out.println("Today is monday");
				break;
			case 4:
				System.out.println("Today is tuesday");
				break;
			case 5:
				System.out.println("Today is wednesday");
				break;
			case 6:
				System.out.println("weekend starts from tomorrow, cause it is thursday");
				break;
			case 7:
				System.out.println("Today is friday, jummah");
				break;
			default:
				System.out.println("invalid day");
				break;
		}
	}
}
