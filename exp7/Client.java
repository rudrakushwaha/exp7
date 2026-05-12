import java.io.*;
import java.net.*;
import java.util.Scanner;


public class Client {
    

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("1.Add 2.Subtract 3.Multiply 4.Divide");

        int choice = sc.nextInt();

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        String op = "";

        switch (choice) {

            case 1:
                op = "add";
                break;

            case 2:
                op = "subtract";
                break;

            case 3:
                op = "multiply";
                break;

            case 4:
                op = "divide";
                break;
        }

        URL url = new URL("http://localhost:8080/" + op + "?a=" + a + "&b=" +b);

        HttpURLConnection con = (HttpURLConnection) url.openConnection();

        BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));

        String line;

        while((line = in.readLine()) != null){
            System.out.println("response " + line);
        }
        in.close();
        sc.close();

    }
}
