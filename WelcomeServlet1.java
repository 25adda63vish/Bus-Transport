
package BusTransport;

import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;


@WebServlet("/WelcomeServlet1")
public class WelcomeServlet1 extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("username") == null) {

            response.sendRedirect("LoginServlet");
            return;
        }

        String username = (String) session.getAttribute("username");

        UserDAO dao = new UserDAO();
        List<User> users = dao.getAllUsers();

        out.println("<html><head><title>Welcome</title>");
        out.println("<style>");
        out.println("body{font-family:Arial;background:#eef1f5}");
        out.println(".box{width:650px;margin:40px auto;background:white;padding:25px;border-radius:8px;box-shadow:0 2px 10px #ccc}");
        out.println("h2{color:#315879}");
        out.println("table{width:100%;border-collapse:collapse}");
        out.println("th,td{border:1px solid #aaa;padding:8px;text-align:left}");
        out.println("th{background:#dce6ef}");
        out.println(".footer{font-size:11px;color:gray;border-top:1px solid #ddd;margin-top:20px;padding-top:10px}");
        out.println("</style></head><body>");

        out.println("<div class='box'>");
        out.println("<h2>Welcome, " + username + "!</h2>");
        out.println("<p style='color:green'>Login successful.</p>");

        out.println("<b>Registered Users</b>");
        out.println("<table>");
        out.println("<tr><th>ID</th><th>Username</th><th>Email</th><th>Created</th></tr>");

        for (User u : users) {
            out.println("<tr>");
            out.println("<td>" + u.getId() + "</td>");
            out.println("<td>" + u.getUsername() + "</td>");
            out.println("<td>" + u.getEmail() + "</td>");
            out.println("<td>" + u.getCreatedAt() + "</td>");
            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<p><a href='WelcomeServlet?logout=true'>Logout</a></p>");

        out.println("<div class='footer'>Student: YOUR_REGISTER_NUMBER | Server time: " + new Date() + "</div>");

        out.println("</div></body></html>");

        if ("true".equals(request.getParameter("logout"))) {
            session.invalidate();
        }
    }
}
