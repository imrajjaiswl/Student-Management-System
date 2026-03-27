import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class ShowAll extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
{
PrintWriter out=response.getWriter();
out.println("<html>");
out.println("<body>");
out.println("<link rel='stylesheet' href='abc.css'>");
out.println("<body> <div id='mymenu'><ul> <li> Home </li><li><a href='insertdemo.html'> Insert </a></li><li><a href='searchdemo.html'> Search </a></li><li><a href='ShowAll'> ShowAll </a></li><li><a href='updatedemo.html'> Update </a></li><li><a href='deletedemo.html'> Delete </a></li><li><a href='login.html'> LogIn </a></li></ul></div>");

try
{
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con=DriverManager.getConnection("jdbc:mysql:///ajava58?useSSL=false","root","root");
	Statement st=con.createStatement();	
	ResultSet rs=st.executeQuery("select * from insmarks");
	out.println("<center>");
    out.println("<table cellpadding='10'>");
    out.println("<tr>");
    out.println("<td> RNo. </td>");
    out.println("<td> Name </td>");
    out.println("<td> Phy </td>");
    out.println("<td> Che </td>");
    out.println("<td> Maths </td>");
    out.println("</tr>");
	while(rs.next())
	{
    out.println("<tr>");
    out.println("<td> "+rs.getString(1)+" </td>");
    out.println("<td> "+rs.getString(2)+" </td>");
    out.println("<td> "+rs.getString(3)+" </td>");
    out.println("<td> "+rs.getString(4)+" </td>");
    out.println("<td> "+rs.getString(5)+" </td>");
    out.println("</tr>");
	}
    out.println("</table>");
    out.println("</center>");
    out.println("</div>");
      con.close();
}
catch(Exception e)
{
out.println(e);
}
out.println("</body>");
out.println("</html>");
out.close();
}
}