import java.io.*;
import java.net.*;

public class Server {

    public static void main(String[] args) {
        
        ServerSocket server = new ServerSocket(8080);

        System.out.println("server running at port 8080");

        while(true){

            Socket socket = server.accept();

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            OutputStream out = socket.getOutputStream();

            String request = in.readLine();

            System.out.println("REQUEST " + request);


            String path = request.split(" ")[1];

            String op = path.split("\\?")[0].substring(1);

            String query = path.split("\\?")[1];

            int a = Integer.parseInt(query.split("&")[0].split("=")[1]);
            int b = Integer.parseInt(query.split("&")[1].split("=")[1]);

            double result = 0;

            if (op.equals("add"))
                result = a + b;

            else if (op.equals("subtract"))
                result = a - b;

            else if (op.equals("multiply"))
                result = a * b;

            else if (op.equals("divide"))
                result = (double) a / b;

            String response = 
                    "\"operation\":\"" + op + 
                    "\", \"result\" :" + result + "}";

            String http = 
            "HTTP/1.1 200 OK\r\n\r\n" + response;
                    
            out.write(http.getBytes());

            out.flush();
            socket.close();
        }

    }
    
}
