import java.util.Arrays;

public class ProdFib {
	public static long[] productFib(long prod) {
		long a = 0L;
		long b = 1L;
		long sum = 1L;

		while (a * b < prod) {
			a = b;
			b = sum;
			sum = a + b;
		}

		return new long[]{a, b, a * b == prod ? 1 : 0};
   	}

	public static void main(String[] args){
		System.out.println(Arrays.toString(productFib(Integer.parseInt(args[0]))));
	}
}