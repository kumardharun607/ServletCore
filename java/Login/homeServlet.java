package Login;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/homesession")
public class homeServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		HttpSession session=req.getSession(false);
		if(session==null || session.getAttribute("userId")==null)
		{
			resp.setContentType("text/html");
			PrintWriter out=resp.getWriter();
			out.println("First Login..........");
			RequestDispatcher r=req.getRequestDispatcher("Login.html");
			System.out.println("Login html loaded");
			r.include(req, resp);
		}
		else {
			int uid=(Integer) session.getAttribute("userId");
			resp.sendRedirect("Home.html?userId="+uid);
		}
	}

}
