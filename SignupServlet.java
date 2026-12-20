
package BusTransport;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;


@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        User u = new User(username, password, email);

        UserDAO dao = new UserDAO();

        boolean result;

        try {
            result = dao.register(u);

        } catch (RuntimeException e) {

            e.printStackTrace();

            out.println("<h2>Database Error!</h2>");
            out.println("<p>Check Eclipse Console</p>");
            return;
        }

        out.println("<html><body style='font-family:Arial;background:#eef1f5'>");
        out.println("<div style='background:white;width:400px;margin:50px auto;padding:25px;border-radius:8px'>");

        if (result) {
            out.println("<h2>Sign-up successful</h2>");
            out.println("<a href='LoginServlet'>Login Now</a>");
        } else {
            out.println("<h2>Username already exists</h2>");
            out.println("<a href='signup.html'>Try Again</a>");
        }

        out.println("<hr><small>Student: YOUR_REGISTER_NUMBER</small>");
        out.println("</div></body></html>");
    }
}
