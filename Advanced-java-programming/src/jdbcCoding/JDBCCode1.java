package jdbcCoding;
import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCCode1 {
//tinyurl.com/gqt-softwares
	public static void main(String[] args) {
	try {
		//load the driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver is loaded");
		//establish connection
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db","root","SPsh@578");
				if(con==null) {
					System.out.println("Connection faild");
				}
				else {
					System.out.println("Connection Established");
				}
	}catch(Exception e) {
		e.printStackTrace();
	}
	}
}

