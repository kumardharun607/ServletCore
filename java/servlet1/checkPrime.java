package servlet1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/checkPrime")
public class checkPrime extends GenericServlet{
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		int n=Integer.parseInt(req.getParameter("n"));
		boolean isPrime=check_prime(n);
		String msg="";
		PrintWriter out=res.getWriter();
		if(isPrime)
		{
			msg="The give number is prime number";
			
		}
		else {
			
			msg="The given number is not a prime number";
			
		}
		out.println("{\"isPrime\": " + isPrime + ", \"msg\": \"" + msg + "\"}");
		System.out.println("Done");
		
		
		
	}
	public boolean check_prime(int n)
	{
		if(n==0||n==1)
		{
			return false;
		}
		for(int i=2;i<n;i++)
		{
			if(n%i==0)
			{
				return false;
			}
		}
		return true;
	}

}
