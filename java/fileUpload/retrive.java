package fileUpload;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/retrivefile")
public class retrive extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int id = Integer.parseInt(req.getParameter("id"));
		try {
			
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/file_db","root","1@Sumathi");
		PreparedStatement ps = c.prepareStatement(
		    "SELECT file FROM files WHERE id=?"
		);
		ps.setInt(1, id);

		ResultSet rs = ps.executeQuery();

		if (rs.next()) {
		    byte[] fileData = rs.getBytes("file");

		    resp.setContentType("application/pdf"); // or dynamic
		    resp.setContentLength(fileData.length);

		    OutputStream os = resp.getOutputStream();
		    os.write(fileData);
		    os.flush();
		    os.close();
		}
		}catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
