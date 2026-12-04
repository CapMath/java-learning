public class WhoLikesIt {
    public static String whoLikesIt(String... names) {
        int nameNumber = names.length;
        if(nameNumber == 0){
            return "no one likes this";
        }
        if(nameNumber == 1){
            return names[0] + " likes this";
        }

        if(nameNumber == 2) {
            return names[0] + " and " + names[1] + " like this";
        }

        if(nameNumber == 3) {
            return names[0] + ", "+ names[1] + " and " + names[2] + " like this";
        }

        return names[0] + ", "+ names[1] + " and " + (nameNumber - 2) + " others like this";
    }

    public static void main(String[] args) {
        System.out.println(whoLikesIt(args));
    }
}