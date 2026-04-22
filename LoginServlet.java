package web.handler;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import web.service.LoginService;

/**
 * Handles login requests coming from login.html.
 */
public class LoginServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
			throws IOException, ServletException {
		// Redirect GET handling to POST logic so both work the same way
		doPost(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
			throws IOException, ServletException {

		// Read the values sent by the form
		String username = req.getParameter("username");
		String password = req.getParameter("passwd");
		String dob = req.getParameter("dob");

		// Default result is fail unless all values match
		String status = "fail";

		if (LoginService.login(username, password, dob)) {
			status = "success";
		}

		// I used the page title as the easiest value for Selenium to verify
		resp.setContentType("text/html");

		PrintWriter out = resp.getWriter();
		out.println("<html>");
		out.println("<head><title>" + status + "</title></head>");
		out.println("<body>");
		out.println("<h2>Login status: " + status + "</h2>");
		out.println("</body>");
		out.println("</html>");
	}
}