package servlet1;



import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/demo")
public class demo extends GenericServlet{
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		  res.setContentType("text/html");
		RequestDispatcher r=req.getRequestDispatcher("/header");
		r.include(req, res);
		
		PrintWriter out=res.getWriter();
		out.println("\t\t\tThis is Main Part..........");
		
		r=req.getRequestDispatcher("/footer");
		r.include(req, res);
		r=req.getRequestDispatcher("/DEMO1.html");
		r.include(req, res);

		r=req.getRequestDispatcher("/JSP1.jsp");
		r.include(req, res);
		System.out.println("This is servicess method");
		

	}

}
