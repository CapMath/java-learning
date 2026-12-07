public class ProdFib {
	public static long productFib(long prod) {
		int[] fib = new int[3];
		fib[0] = 0;
		fib[1] = 1;
		fib[2] = 1;

		for (int i = 0; i < 5; i++) {
			//int next = fib[1] + fib[2];
			fib[0] = fib[1];
			fib[1] = fib[2];
			fib[2] = fib[0] + fib[1];
		}

		return 5;
   	}

	public static void main(String[] args){
		System.out.println(productFib(5));
	}
}