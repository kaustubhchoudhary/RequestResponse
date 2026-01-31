package req.rsp;

import java.time.LocalDateTime;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

public class Ex07TimeLogListener implements ServletContextListener {

	@Override
	public void contextInitialized(ServletContextEvent sce) {
		System.out.println("Time of startup: " + LocalDateTime.now());
	}

	@Override
	public void contextDestroyed(ServletContextEvent sce) {
		System.out.println("Time of cleanup: " + LocalDateTime.now());
	}
}
