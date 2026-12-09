public class TrailZeroes {
    public static int zeros(int n) {
        int iterator = 1;
        int num = 0;
        while (n >= iterator) {
            iterator *= 5;
            num += n / iterator;
        }

        return num;
    }

    public static void main(String[] args) {
        System.out.println(zeros(26));
    }

}
