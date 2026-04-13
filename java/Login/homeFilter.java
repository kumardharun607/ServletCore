package Login;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;

import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;



@WebFilter("/homesession")
public class homeFilter implements javax.servlet.Filter{
	  @Override
	    public void init(FilterConfig filterConfig) throws ServletException {
	        // initialization logic (optional)
	    }
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest req=(HttpServletRequest)request;
		HttpServletResponse res=(HttpServletResponse)response;
		
		HttpSession session=req.getSession(false);
		if(session!=null && session.getAttribute("userId")!=null)
		{
			chain.doFilter(request, response);
			return;
		}
		else if(session==null || session.getAttribute("userId")==null)
		{
			String token=null;
			Cookie cookies[]=req.getCookies();
			Cookie cok=null;
			if(cookies!=null)
			{
				for(Cookie c:cookies)
				{
					if(c.getName().equals("remember"))
					{
						cok=c;
						token=c.getValue();
						System.out.println("old token "+token);
					}
				}
				
			}
			
			if(cok==null)
			{
				res.setContentType("text/html");
				PrintWriter out=res.getWriter();
				out.println("First  Login..........");
				RequestDispatcher r=req.getRequestDispatcher("Login.html");
				r.include(req, res);
				return;
			}
			else {
				
				try {
					
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/login_db","root","1@Sumathi");
					PreparedStatement ps=c.prepareStatement("SELECT user_id FROM remember_me WHERE token=?");
					ps.setString(1, token);
					ResultSet rs=ps.executeQuery();
					int user_id=0;
					if(rs.next())
					{
						user_id=rs.getInt(1);
					}
					ps=c.prepareStatement("UPDATE remember_me SET token=?,expiry=? WHERE user_id=?");
					token t=new token();
					token=t.generatetoke();
					System.out.println("New token "+token);
					ps.setString(1, token);
					ps.setTimestamp(2, new Timestamp(System.currentTimeMillis()+7L*24*60*60*1000));
					ps.setInt(3, user_id);
					ps.executeUpdate();
					Cookie ncookie=new Cookie("remember", token);
					ncookie.setHttpOnly(true);
					ncookie.setSecure(true);
					ncookie.setPath(req.getContextPath());
					ncookie.setMaxAge(7*24*60*60);
					res.addCookie(ncookie);
					session=req.getSession();
					session.setAttribute("userId", user_id);
					chain.doFilter(request, response);
				}catch (Exception e) {
					e.printStackTrace();
				}
			}
			
		}
		
	}
	 @Override
	    public void destroy() {
	        // cleanup logic (optional)
	    }

	
}


