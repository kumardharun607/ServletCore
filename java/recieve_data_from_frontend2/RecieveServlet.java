package recieve_data_from_frontend2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;

@WebServlet("/RecieveServlet")
public class RecieveServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		BufferedReader reader=req.getReader();
		StringBuilder sb=new StringBuilder();
		String line;
		while((line=reader.readLine())!=null)
		{
			sb.append(line);
		}
		String json=sb.toString();
		Gson g=new Gson();
		Root r=g.fromJson(json, Root.class);
		System.out.println(r);
		PrintWriter out=resp.getWriter();
		out.println(g.toJson("Send_data.html"));
	     
	}

}
