public class TypeCasting{
	public static void main(String args[]){
		int myScore=89;
		double maxScore=52;

		double percentage = (double) myScore / maxScore * 100d;

		System.out.println(percentage);
	}
}
