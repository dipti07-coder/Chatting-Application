import java.io.*;
import java.net.*;

class Client {

	public static void main(String[] args) throws Exception {
		
		Socket s1 = new Socket (InetAddress.getByName("localhost"), 5000);
		
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(s1.getOutputStream()));
		BufferedReader br = new BufferedReader(new FileReader("Client.txt"));
		
		System.out.println("Sending some message File to Server");

		String message = br.readLine();

        bw.write(message);
        bw.newLine();
        bw.flush();

		s1.close();
		bw.close();
		br.close();

	}
}
