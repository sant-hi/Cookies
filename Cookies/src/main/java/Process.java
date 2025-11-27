import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/Process")
public class Process extends HttpServlet{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String uname=req.getParameter("uname");
		String email=req.getParameter("mail");
		long phone=Long.parseLong(req.getParameter("phone"));
		String pwd=req.getParameter("pwd");
		
		//step:1&2 identify all numerical values & convert numerical values to string
		Long i1=new Long(phone);
		String phone_str=i1.toString();
		
		//step:3  create the cookie
		Cookie c1=new Cookie("user_name",uname);
		Cookie c2=new Cookie("user_email",email);
		Cookie c3=new Cookie("user_phone",phone_str);
		Cookie c4=new Cookie("user_pwd",pwd);
		
		//step:4 deploy the cookie
		resp.addCookie(c1);
		resp.addCookie(c2);
		resp.addCookie(c3);
		resp.addCookie(c4);
		
		PrintWriter writer = resp.getWriter();
		writer.println(uname);
		writer.println(email);
		writer.println(phone);
	}
}
