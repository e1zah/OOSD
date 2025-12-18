import java.util.Random;

public class Anonymous {

	public Anonymous() {
		Random generator = new Random();
		int number = generator.nextInt(10);

		System.out.println("The square of " + number + " is " + findSquare(number));
		System.out.println("The square of 100 " + " is " + findSquare(100));

	}

	public int findSquare(int n) {
		return n * n;
	}

	public static void main(String[] args) {
		new Anonymous();
	}

}
