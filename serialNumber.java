package ReceiptVoucher;

import java.util.Random;
// Serial number code to be printed on each receipt for customers
public class serialNumber extends Group14 {
    public static String generateSerialNumber() {
        String characters = "0123456789";
        int length = 4;
        StringBuilder sb = new StringBuilder();

        Random random = new Random();
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            sb.append(characters.charAt(index));
        }

        return sb.toString();
    }

}
