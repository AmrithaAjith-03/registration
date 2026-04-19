package registr;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class form extends HttpServlet
{
	public void service(HttpServletRequest req,HttpServletResponse res) throws IOException
	{
		String f=req.getParameter("user1");
		PrintWriter writer=res.getWriter();
//		writer.print(f+" ");
		
		String l=req.getParameter("user2");
		PrintWriter writer1=res.getWriter();
//		writer1.print(l+" ");
		
		String m=req.getParameter("user3");
		PrintWriter writer2=res.getWriter();
//		writer2.print(m+" ");
		
		int a=Integer.parseInt(req.getParameter("user4"));
		PrintWriter writer3=res.getWriter();
//		writer3.print(a+" ");
		
		String g=req.getParameter("user5");
		PrintWriter writer4=res.getWriter();
//		writer4.print(g+" ");
		
		String ad=req.getParameter("user6");
		PrintWriter writer5=res.getWriter();
//		writer5.print(ad+" ");
		
		writer.print("Hi "+f+" "+l +" you logged in succesfully");
		
		
		
	}
}
