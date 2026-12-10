package com.saheel.MODULE1.INTRODUCTION;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application implements CommandLineRunner {

	/*
	 * FIELD INJECTION (kept here for future reference, not used)
	 *
	 * @Autowired
	 * private NotificationService notificationService;
	 *
	 * It works and is short, but it has drawbacks:
	 *  1. The field cannot be final, so the dependency can be changed after creation.
	 *  2. Dependencies are hidden. Nothing in the constructor tells you what the class needs.
	 *  3. Hard to unit test. You cannot create the object with new Application(mock);
	 *     you need reflection or a Spring context to set the field.
	 *  4. The class can be created in an invalid state, with the dependency null.
	 *  5. It makes it easy to keep adding dependencies until the class does too much.
	 */

	/*
	 * CONSTRUCTOR INJECTION (used here, the preferred approach)
	 *
	 *  1. The field is final, so the dependency is immutable and always set.
	 *  2. Required dependencies are explicit in the constructor signature.
	 *  3. Easy to test: new Application(mockNotificationService).
	 *  4. The object can never exist without its dependencies.
	 *  5. A long constructor parameter list is a visible hint that the class has too many responsibilities.
	 *  6. @Autowired is optional when a class has a single constructor.
	 */
	private final NotificationService notificationService;

	// No @Qualifier needed: notification.type in application.properties decides
	// which implementation is registered, so only one bean exists.
	public Application(NotificationService notificationService) {
		this.notificationService = notificationService;
	}

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Override
	public void run(String... args) {
		// Tight coupling (avoid): the class creates its own dependency, so it is stuck with one implementation.
		// EmailNotificationService notificationServiceObj = new EmailNotificationService();

		// Loose coupling: depend on the interface, and let Spring supply the implementation.
		notificationService.send("Hello from the notification service");
	}
}