package networking;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;

public class ClientCode1 {
public static void main(String[] args) throws Exception {
	Socket csoc=new Socket("192.168.110.208",5000);
	OutputStream os=csoc.getOutputStream();
	DataOutputStream dos=new DataOutputStream(os);
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter the message");
	String messageString=sc.nextLine();
	dos.writeUTF(messageString);
}

}
