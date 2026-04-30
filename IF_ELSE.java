public class IF_ELSE{
	public static void main(String[] args){
		String country = "ENGLAND";

		if(country == "ENGLAND"){
			System.out.println("John is from ENGLAND");
		} else if(country == "TURKEY"){
			System.out.println("Cemil is from Turkey");
		} else {
			System.out.println("Cemil is from Unknown country");
		}

		int time = 18;

		String message = (time >= 18) ? "Good Evening" : "Good Morning";

		System.out.println(message);	
	}
}
