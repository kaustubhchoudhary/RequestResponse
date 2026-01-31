package req.rsp;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Ex06LoginFilter implements Filter {

	@Override
	public void init(FilterConfig filterConfig) throws ServletException {
		System.out.println("\n Filters init is called");
	}

	@Override
	public void destroy() {
		System.out.println("\n Filters destroy is called");
	}

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse rsp = (HttpServletResponse) response;

		String username = req.getParameter("username");
		String password = req.getParameter("password");

		if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
			System.out.println("\n Username or password is empty");
			rsp.sendRedirect("error.html");

		} else {
			System.out.println("\n All good, forwarding to LoginServlet");
			
			long start = System.currentTimeMillis();
			
			// During request
			
			chain.doFilter(request, response);
			
			// During Response
			
			long complete = System.currentTimeMillis();
			
			System.out.println("\n Total time of request: " + (complete - start));
			
			System.out.println("\n All good, returning response");
		}

	}

}
