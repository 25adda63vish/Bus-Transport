
package BusTransport;


import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;



@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        showLogin(request, response);
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        if (dao.login(username, password)) {

            HttpSession session = request.getSession();
            session.setAttribute("username", username);

            response.sendRedirect("WelcomeServlet");

        } else {

            request.setAttribute("error",
                                 "Invalid username or password");

            showLogin(request, response);
        }
    }

    private void showLogin(HttpServletRequest request,
                           HttpServletResponse response)
                           throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String error = (String) request.getAttribute("error");

        out.println("<html><head><title>Login</title>");
        out.println("<style>");
        out.println("body{font-family:Arial;background:#eef1f5}");
        out.println(".box{width:400px;margin:50px auto;background:white;padding:25px;border-radius:8px;box-shadow:0 2px 10px #ccc}");
        out.println("h2{color:#315879}");
        out.println("input{width:100%;padding:10px;margin:10px 0}");
        out.println("button{background:#315879;color:white;padding:10px 20px;border:0}");
        out.println(".error{color:red}");
        out.println("</style></head><body>");

        out.println("<div class='box'>");
        out.println("<h2>Bus Transport Login</h2>");

        if (error != null) {
            out.println("<p class='error'>" + error + "</p>");
        }

        out.println("<form action='LoginServlet' method='post'>");
        out.println("Username:<input type='text' name='username' required>");
        out.println("Password:<input type='password' name='password' required>");
        out.println("<button type='submit'>Login</button>");
        out.println("</form>");

        out.println("<p>New user? <a href='signup.html'>Sign Up</a></p>");
        out.println("<hr><small>Student: YOUR_REGISTER_NUMBER</small>");
        out.println("</div></body></html>");
    }
}