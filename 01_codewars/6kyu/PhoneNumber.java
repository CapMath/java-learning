public class PhoneNumber {
    public static String createPhoneNumber(int[] numbers) {
        String phone = "(";
        for (int i = 0; i < 10; i++) {
            phone += numbers[i];
            switch(i) {
                case 2 -> phone += ") ";
                case 5 -> phone += "-";
            }
        }
        return phone;
    }

    public static String createPhoneNumberMask(int[] numbers) {
        String phoneNumber = "(xxx) xxx-xxxx";
        for(int i : numbers) {
            phoneNumber = phoneNumber.replaceFirst("x", Integer.toString(i));
        }

        return phoneNumber;
    }

    public static void main(String[] args){
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0};
        System.out.println(createPhoneNumber(numbers));
        System.out.println(createPhoneNumberMask(numbers));
    }
}
