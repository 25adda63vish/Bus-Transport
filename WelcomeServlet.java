
package BusTransport;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = null;
        int visits = 0;

        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie c : cookies) {

                if (c.getName().equals("username")) {
                    username = c.getValue();
                }

                if (c.getName().equals("visits")) {
                    try {
                        visits = Integer.parseInt(c.getValue());
                    } catch (NumberFormatException e) {
                        visits = 0;
                    }
                }
            }
        }

        out.println("<html><head><title>Welcome Back</title>");
        out.println("<style>");
        out.println("body{font-family:Arial;background:#eef1f5}");
        out.println(".box{width:450px;margin:50px auto;background:white;");
        out.println("padding:25px;border-radius:8px;box-shadow:0 2px 10px #ccc}");
        out.println("h2{color:#315879}");
        out.println(".footer{font-size:11px;color:gray;border-top:1px solid #ddd;margin-top:20px;padding-top:10px}");
        out.println("</style></head><body><div class='box'>");

        if (username == null) {

            out.println("<h2>Hello, Guest!</h2>");
            out.println("<a href='name.html'>Enter Username</a>");

        } else {

            visits++;

            Cookie visitCookie =
                new Cookie("visits", String.valueOf(visits));

            visitCookie.setMaxAge(60 * 60 * 24);
            visitCookie.setPath(request.getContextPath().isEmpty()
                                ? "/" : request.getContextPath());

            response.addCookie(visitCookie);

            out.println("<h2>Welcome back, " + username + "!</h2>");
            out.println("<p>You have visited this page " +
                        visits + " times.</p>");

            out.println("<a href='WelcomeServlet'>Refresh</a>");
        }

        out.println("<div class='footer'>Student: YOUR_REGISTER_NUMBER</div>");
        out.println("</div></body></html>");
    }
}
