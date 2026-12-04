public class Multiple35 {
    public static int solution(int number) {
        int sum = 0;
        for (int i = 1; i < number; i++) {
            if (i % 5 == 0 || i % 3 == 0){
                sum += i;
            }
        }

        return sum;
    }

    public static void main(String[] args) {
        System.out.println(
            solution(Integer.parseInt(args[0]))
        );
    }
}
