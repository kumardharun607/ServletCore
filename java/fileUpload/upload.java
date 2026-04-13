package fileUpload;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@WebServlet("/upload")
@MultipartConfig
public class upload extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id=Integer.parseInt(req.getParameter("uploadid"));
		Part part=req.getPart("fileupload");
		InputStream i=part.getInputStream();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/file_db","root","1@Sumathi");
			PreparedStatement ps=c.prepareStatement("INSERT INTO FILEs VALUES(?,?)");
			ps.setInt(1, id);
			ps.setBlob(2, i);
			ps.executeUpdate();
			System.out.println("Done");
			PrintWriter out=resp.getWriter();
			out.println("File uploaded");
		
		
		} catch (ClassNotFoundException |SQLException  e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	
		
	}

}
