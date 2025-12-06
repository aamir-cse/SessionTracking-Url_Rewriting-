package url;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/set")
public class SetUrl extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	 String s1 = request.getParameter("book1");
	 String s2 = request.getParameter("book2");
	 String s3 = request.getParameter("book3");
	 PrintWriter pw = response.getWriter();
	 pw.println("<html><body bgcolor=yellow text=green><center>");
	 pw.println("<h1>Your Books Are Added to Card</h1>");
	 pw.println("<a href=get?book1="+s1+"&book2="+s2+"&book3="+s3+"><u>Next</u></a>");
	 pw.println("</center></body></html>");
	}

}
