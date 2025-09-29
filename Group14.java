package ReceiptVoucher;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Group14 {
    // Create an instance of InventorySystem
    private static itemsDataBase.InventorySystem inventorySystem = new itemsDataBase().new InventorySystem();

    public static void main(String[] args) {

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd" + " HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        String items;
        int quantity = 0;
        Scanner sc = new Scanner(System.in);
        BigDecimal itemTotals = BigDecimal.ZERO;
        BigDecimal discount, unitPrice = BigDecimal.ZERO;
        BigDecimal total = BigDecimal.ZERO;

        float billTotal;
        float cashPaid;
        float balance;

        StringBuilder sb = new StringBuilder();
        // Call method to get item data from the database
        inventorySystem.getItemsData();


        do {
            System.out.println("Enter an Item: ");
            items = sc.nextLine();
            if (!items.equalsIgnoreCase("exit")) {
                System.out.print("Enter number of Quantity needed: ");
                quantity = sc.nextInt();

                // Get unit price from the database
                unitPrice = inventorySystem.getPrice(items);

                BigDecimal itemTotal = unitPrice.multiply(BigDecimal.valueOf(quantity));
                itemTotals = itemTotals.add(itemTotal); // Accumulate total for all items

                sb.append(items).append("\t\t\t\t\t").append(unitPrice).append("\t\t\t\t\t\t").append(quantity)
                        .append("\t\t\t\t\t").append("Gh¢ ").append(itemTotal).append("\n");

                sc.nextLine();
            }

        } while (!items.equalsIgnoreCase("exit"));

        // Calculate total amount for all items
        System.out.println("Total amount: Gh¢ " + itemTotals);


        System.out.println(sb.toString());

        System.out.print("The discount (%) on Item(s) is: ");
        discount = BigDecimal.valueOf(sc.nextFloat());

//        System.out.print("Cash Paid: ");
//        cashPaid = sc.nextFloat();
        billTotal = itemTotals.subtract(discount.multiply(total.divide(BigDecimal.valueOf(100)))).floatValue();

        System.out.println("Bill Total  " + "\t\t" + "Gh¢ " + billTotal);

        System.out.println("\t\t\t\t  YEHOWA NYE NUTIFAFA");
        System.out.println("\t\t\t  Email: " + "larrycoleman908@gmail.com");
        System.out.println("\t\t\t Location: " + "Dansoman Yellow House-Glefe");
        System.out.println("\t\t\t\t" + "0242349764 " + "/" + " 0247711680");
        System.out.println(" \t\t\t\t\t\t\t\t   OFFICIAL RECEIPT");
        System.out.println(" SN:\t\t" + serialNumber.generateSerialNumber()); // replace with your serial number logic
        System.out.println(" Item(s)  " + "\t\t\t Unit Price " + " \t\t\t Quantity " + "\t\t\t Total Amount ");

        System.out.println(
                "---------------------------------------------------------------------------------------------------------------------");
        System.out.println(sb.toString() + "\t\t\t\t\t" + unitPrice + "\t\t\t\t\t\t" + quantity + "\t\t\t\t\t" + "Gh¢ " + itemTotals);

        System.out.println(
                "---------------------------------------------------------------------------------------------------------------------");
        System.out.print("Cash Paid: ");
        cashPaid = sc.nextFloat();
        balance = cashPaid - billTotal;
        System.out.println(
                "---------------------------------------------------------------------------------------------------------------------");
        System.out.println("Billing Total " + "\t\t\t\t\t\t\t      Gh¢ " + billTotal);
        System.out.println("Amount Paid: " + "\t\t\t\t\t\t\t      Gh¢ " + cashPaid);
        System.out.println(
                "---------------------------------------------------------------------------------------------------------------------");
        System.out.println("Balance: " + "\t\t\t\t\t\t\t\t      Gh¢ " + balance);
        System.out.println(
                "---------------------------------------------------------------------------------------------------------------------");

        System.out.println("Thank you for shopping with us! Hoping to see you again");
        System.out.println("Please Check goods, receipt and cash");
        System.out.println("Goods sold are not refundable");

        System.out.println("\t\t\t\t\t" + dtf.format(now));
        sc.close();
    }
}
