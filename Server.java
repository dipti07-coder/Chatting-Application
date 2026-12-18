import java.io.*;
import java.net.*;

class Server {

	public static void main(String[] args) throws Exception{
		String message;
		ServerSocket ss = new ServerSocket(5000);
		System.out.println("Waiting for client request....");
		Socket s1 =ss.accept();
		System.out.println("Connected with Client successfully");
		
		BufferedReader br = new BufferedReader (new InputStreamReader(s1.getInputStream()));
	    message = br.readLine();
	    System.out.println(message);

		ss.close();
		s1.close();
		br.close();
		
	}
}
