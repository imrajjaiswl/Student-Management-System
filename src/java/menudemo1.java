import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class menudemo1 extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
{
PrintWriter out=response.getWriter();
//Cookie ck[]=request.getCookies();
//Cookie ck2[]=request.getCookies();
HttpSession session=request.getSession();
String s1=(String)session.getAttribute("un");
//if(ck!=null&&ck2!=null)
if(s1!=null)
{
out.println("<html>");
out.println("<body>");
out.println("<link rel='stylesheet' href='abc.css'>");
out.println("<body> <div id='mymenu'><ul> <li> Home </li><li><a href='insertdemo.html'> Insert </a></li><li><a href='searchdemo.html'> Search </a></li><li><a href='ShowAll'> ShowAll </a></li><li><a href='updatedemo.html'> Update </a></li><li><a href='deletedemo.html'> Delete </a></li><li><a href='Logout'> LogOut </a></li></ul></div>");
//out.println("Welcome  " +ck[0].getValue());
//out.println("Welcome  " +ck2[1].getValue());
out.println("Welcome  " +s1);
}
else
{
    out.println("<h1>please login first</h1>");
}

out.println("</body>");
out.println("</html>");
out.close();
}
}