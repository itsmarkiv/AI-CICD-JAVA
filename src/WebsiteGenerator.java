import java.io.FileWriter;
import java.util.Scanner;

public class WebsiteGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter website type (portfolio/survey): ");
        String input = sc.nextLine().toLowerCase();

        try {
            FileWriter writer = new FileWriter("output/index.html");

            if (input.contains("portfolio")) {
                writer.write("<h1>My Portfolio</h1><p>Welcome to my portfolio</p>");
            } else if (input.contains("survey")) {
                writer.write("<h1>Survey Form</h1><form><input type='text'></form>");
            } else {
                writer.write("<h1>Default Website</h1>");
            }

            writer.close();
            System.out.println("Website generated successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
