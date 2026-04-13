package servlet1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

import com.google.gson.Gson;


@WebServlet("/fetch_data")
public class fetch_data extends GenericServlet{
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		BufferedReader bf=req.getReader();
		StringBuilder sb=new StringBuilder();
		String line;
		while((line=bf.readLine())!=null)
		{
			sb.append(line);
			
		}
		String json=sb.toString();
		Gson gson=new Gson();
		User user=gson.fromJson(json, User.class);
		System.out.println("data saved");
		System.out.println(user);
		PrintWriter out=res.getWriter();
		out.println(gson.toJson(user));
	}
}
