package recieve_data_from_frontend;

import java.io.BufferedReader;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;

@WebServlet("/RecieveData1")
public class RecieveData1 extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		Gson g=new Gson();
		BufferedReader reader=req.getReader();
		StringBuilder sb=new StringBuilder();
		String line;
		while((line=reader.readLine())!=null)
		{
			sb.append(line);
		}
		String json=sb.toString();
		
			Root r=	g.fromJson(json, Root.class);
			System.out.println(r);
			System.out.println("done");
			json=g.toJson(r);
			System.out.println(json);
	}

}
