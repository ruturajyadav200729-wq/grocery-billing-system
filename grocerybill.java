
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class grocerybill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no of items:");
        int n = sc.nextInt();
        sc.nextLine();

        String[] items = new String[n];
        float[] prices = new float[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter item name:");
            items[i] = sc.nextLine();

            System.out.println("Enter price:");
            prices[i] = sc.nextFloat();
            sc.nextLine();
        }

        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter format =
        DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("\nDate & Time: " + now.format(format));

        System.out.println("\n------- YOUR BILL -------");

        float total = 0;

        for (int i = 0; i < n; i++) {
            System.out.println(items[i] + " : " + prices[i]);
            total += prices[i];
        }

        float cgst = total * 0.09f;
        float sgst = total * 0.09f;
        float totalTAX = cgst + sgst;

        double discount = 0;

        if (total > 1000) {
            System.out.println("YOU RECEIVED A DISCOUNT");
            discount = total * 0.10;
            System.out.println("Discount: " + discount);
        }

        if (total > 5000) {
            String[] gifts = {"MIXER", "I PHONE", "LED T.V", "OVEN"};

            Random rand = new Random();

            int randomIndex = rand.nextInt(gifts.length);
            int codeNumber = 1000 + rand.nextInt(9000);

            String giftCode = "GIFT-" + codeNumber;

            System.out.println("Congratulations! You won: "
            + gifts[randomIndex]);

            System.out.println("Gift Voucher: " + giftCode);
        }
        else {
            System.out.println("BUY ABOVE 5000 TO GET A GIFT");
        }

        double finalTotal = total + totalTAX - discount;

        if (total < 1000) {
            System.out.println("YOU MISSED A DISCOUNT!");
        }

        System.out.println("\n------- FINAL BILL -------");

        System.out.printf("Total       : %.2f%n", total);
        System.out.printf("CGST (9%%)   : %.2f%n", cgst);
        System.out.printf("SGST (9%%)   : %.2f%n", sgst);
        System.out.printf("Total Tax   : %.2f%n", totalTAX);
        System.out.printf("Discount    : %.2f%n", discount);
        System.out.printf("Final Total : %.2f%n", finalTotal);

        System.out.println("--------------------------");

        try (PrintWriter writer =
        new PrintWriter(new FileWriter("receipt.txt"))) {

            writer.println("======= RECEIPT =======");
            writer.println("Date & Time: " + now.format(format));

            for (int i = 0; i < n; i++) {
                writer.printf("%-15s : %.2f%n",
                items[i], prices[i]);
            }

            writer.println("-----------------------");

            writer.printf("Total       : %.2f%n", total);
            writer.printf("CGST        : %.2f%n", cgst);
            writer.printf("SGST        : %.2f%n", sgst);
            writer.printf("Total Tax   : %.2f%n", totalTAX);
            writer.printf("Discount    : %.2f%n", discount);
            writer.printf("Final Total : %.2f%n", finalTotal);

            writer.println("=======================");

            System.out.println("Receipt saved successfully!");

        }
        catch (IOException e) {
            System.out.println("Error saving receipt!");
        }
        System.out.println(new java.io.File("receipt.txt").getAbsolutePath());

        sc.close();
    }
}
