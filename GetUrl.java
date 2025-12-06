package url;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/get")
public class GetUrl extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String s1 = request.getParameter("book1");
		String s2 = request.getParameter("book2");
		String s3 = request.getParameter("book3");
		PrintWriter pw = response.getWriter();
		pw.println("<html><body bgcolor=yellow text=green><center>");
		pw.println("<h1>Selected Books</h1></center>");
		if(!s1.equals("null"))
		{
			pw.println(s1+"<br>");
		}
		if(!s2.equals("null"))
		{
			pw.println(s2+"<br>");
		}
		if(!s3.equals("null"))
		{
			pw.println(s3+"<br>");
		}
		pw.println("</body></html>");
	}

}
