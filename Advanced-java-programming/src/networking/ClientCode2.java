package networking;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;
import java.net.ServerSocket;
public class ClientCode2 {
	public static void main(String[] args) throws Exception {
		Socket csoc=new Socket("192.168.110.208",5000);
		OutputStream os=csoc.getOutputStream();
		DataOutputStream dos=new DataOutputStream(os);
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the message");
		String messageString=sc.nextLine();
		dos.writeUTF(messageString);
		System.out.println("---------------------------");
		InputStream is=csoc.getInputStream();
		DataInputStream dis=new DataInputStream(is);
		messageString =dis.readUTF();
		System.out.println(messageString);
}
}
