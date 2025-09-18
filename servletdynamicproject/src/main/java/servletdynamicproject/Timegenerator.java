package servletdynamicproject;

import java.io.IOException;
import java.time.LocalDateTime;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
@WebServlet("/time")
public class Timegenerator extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException {
		resp.getWriter().print("<h1 align='center'>The time is "+LocalDateTime.now()+"</h1>");                  		
	}

}
