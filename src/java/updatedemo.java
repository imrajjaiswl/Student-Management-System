import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class updatedemo extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
{
PrintWriter out=response.getWriter();
String s1=request.getParameter("n1");
String s2=request.getParameter("n2");
String s3=request.getParameter("n3");
String s4=request.getParameter("n4");
String s5=request.getParameter("n5");
try
{
	Class.forName("com.mysql.cj.jdbc.Driver");
        	Connection con=DriverManager.getConnection("jdbc:mysql:///ajava58?useSSL=false","root","root");
	Statement st=con.createStatement();	
	int x=st.executeUpdate("update insmarks set UNAME='"+s2+"',UPHY='"+s3+"',UCHY='"+s4+"',UMATHS='"+s5+"' where URNO='"+s1+"'");
       response.sendRedirect("ShowAll");
        con.close();
}
catch(Exception e4)
{
out.println(e4);
}
out.close();
}
}