public class RgbToHex {
    public static String rgb(int r, int g, int b) {
        return String.format("%02X%02X%02X", norm(r), norm(g), norm(b));
    }

    public static int norm(int val) {
        val = (val < 0) ? 0 : val;
        val = (val > 255) ? 255 : val;
        return val;
    }

    public static void main(String[] args) {
        System.out.println(rgb(
            Integer.parseInt(args[0]),
            Integer.parseInt(args[1]),
            Integer.parseInt(args[2])
        ));
    }
}
