package web;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;

import web.handler.LoginServlet;
import web.handler.RegistrationServlet;
import web.handler.WelcomeServlet;

/**
 * Starts the Jetty server and maps URL paths to servlets.
 */
public class MyServer {

	private static int PORT = 8082;

	public void start() throws Exception {
		// Create server on local port 8082
		Server server = new Server(PORT);

		// Main context handler for URL routing
		ServletContextHandler handler = new ServletContextHandler(server, "/");

		// Home page
		handler.addServlet(WelcomeServlet.class, "/");

		// Login endpoint
		handler.addServlet(LoginServlet.class, "/login");

		// Registration endpoint
		handler.addServlet(RegistrationServlet.class, "/reg");

		System.out.println("Server started!");
		server.start();
	}

	public static void main(String[] args) throws Exception {
		new MyServer().start();
	}
}