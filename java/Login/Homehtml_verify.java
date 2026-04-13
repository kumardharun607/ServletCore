package Login;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.google.gson.Gson;

@WebServlet("/HomeHtml_Verify")
public class Homehtml_verify extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session=req.getSession(false);
		int sessionuserid=(Integer)session.getAttribute("userId");
		int Htmluserid=Integer.parseInt(req.getParameter("userId"));
		if(sessionuserid==Htmluserid)
		{
			result r=new result();
			r.result=true;
			try {
				
				Class.forName("com.mysql.cj.jdbc.Driver");
				Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/login_db","root","1@Sumathi");
				PreparedStatement ps=c.prepareStatement("SELECT email_id FROM LOGIN WHERE user_ID=?");
				ps.setInt(1, Htmluserid);
				ResultSet rs=ps.executeQuery();
				if(rs.next() )
				{
					r.content="Welcome dear "+rs.getString(1)+" ";
					PrintWriter out=resp.getWriter();
					Gson g=new Gson();
					System.out.println("Homehtml verify");
					out.println(g.toJson(r));
				}
			}catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
	}

}
