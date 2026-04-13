package recieve_data_from_frontend3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;

@WebServlet("/RecieveServlet1")
public class RecieveServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		BufferedReader r=req.getReader();
		StringBuilder sb=new StringBuilder();
		String line;
		while((line=r.readLine())!=null)
		{
			sb.append(line);
		}
		String j=sb.toString();
		Gson g=new Gson();
		Root r1=g.fromJson(j, Root.class);
		System.out.println(r1);
		PrintWriter out=resp.getWriter();
		out.println(g.toJson(r1));
		
	}

}
