package fileUpload;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@WebServlet("/download")
@MultipartConfig
public class download extends HttpServlet {
	
	@Override
	public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int id=Integer.parseInt(req.getParameter("downloadid"));
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/file_db","root","1@Sumathi");
			PreparedStatement ps=c.prepareStatement("SELECT FILE FROM FILES WHERE ID=?");
			ps.setInt(1, id);
			
			ResultSet rs=ps.executeQuery();
			
			
			if(rs.next())
			{
				byte[] bytes;
				bytes=rs.getBytes(1);
				resp.setContentType("application/octet-stream");
	            resp.setHeader("Content-Disposition", "attachment; filename=attachedFile");

	            OutputStream os = resp.getOutputStream();
	            os.write(bytes);
	            os.close();
			}
            

			System.out.println("Done");
			
		
		
		} catch (ClassNotFoundException |SQLException  e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
