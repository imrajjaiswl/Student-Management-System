import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class Logout extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
{
HttpSession session=request.getSession();
//Cookie ck=new Cookie("un","");
//                            ck.setMaxAge(0);
//                            response.addCookie(ck);
//                                    Cookie ck2=new Cookie("up","");
//                            ck2.setMaxAge(0);
//                            response.addCookie(ck2);
                            session.invalidate();
				response.sendRedirect("login.html");
}
}