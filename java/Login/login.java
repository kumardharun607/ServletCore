package Login;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Timestamp;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.google.gson.Gson;

@WebServlet("/loginsession")
public class login extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		boolean remember_me=Boolean.parseBoolean(req.getParameter("remember_me"));
		System.out.println(remember_me);
		
		try {
			PrintWriter out=resp.getWriter();
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/login_db","root","1@Sumathi");
			PreparedStatement ps=c.prepareStatement("SELECT USER_ID,PASSWORD FROM LOGIN WHERE EMAIL_ID=?");
			ps.setString(1, email);
			ResultSet rs=ps.executeQuery();
			if(rs.next() && rs.getString(2).equals(password))
			{
				
				
				int userid=rs.getInt(1);
				if(remember_me)
				{
					token t=new token();
					String token=t.generatetoke();
					System.out.println(token);
					ps=c.prepareStatement("DELETE FROM remember_me WHERE user_id=?" );
					ps.setInt(1, userid);
					ps.executeUpdate();
					ps=c.prepareStatement("INSERT INTO remember_me(user_id,token,expiry) VALUES(?,?,?)");
					ps.setInt(1, userid);
					ps.setString(2, token);
					ps.setTimestamp(3,new Timestamp(System.currentTimeMillis()+7L*24*60*60*1000));
					ps.executeUpdate();
					Cookie cookie=new Cookie("remember", token);
					cookie.setHttpOnly(true);
					cookie.setSecure(true);
					cookie.setPath(req.getContextPath());
					cookie.setMaxAge(7*24*60*60);
					resp.addCookie(cookie);
				}
				HttpSession session=req.getSession();
				if(session!=null)
				{
					session.invalidate();
				}
				session=req.getSession();
				session.setAttribute("userId", userid);
				System.out.println("Done login");
				resp.sendRedirect(req.getContextPath()+"/homesession");
				
			}
			else {
//				Gson g=new Gson();
//				result r=new result();
//				r.result="Invalid credentials";
				resp.setContentType("text/html");
				out.println("Invalid credentials");
				RequestDispatcher r=req.getRequestDispatcher("Login.html");
				r.include(req, resp);
				
				
			}
			
			
			
			
			
			
		}catch (Exception e) {
			e.printStackTrace();
			
		}
	}

}
