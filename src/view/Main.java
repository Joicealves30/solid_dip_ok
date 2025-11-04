package view;

import java.util.Arrays;
import java.util.List;
import model.EmailSender;
import model.NotificationSender;
import model.NotificationService;
import model.SMSSender;

public class Main {

	public static void main(String[] args) {

		
		System.out.println("=== Exemplo 1: Construtor padrão ===");
		NotificationService notificationService1 = new NotificationService();
		notificationService1.notifyUser("Seu código de acesso é @eac82");

		System.out.println("\n=== Exemplo 2: Dependency Injection (DIP) ===");
		
		List<NotificationSender> senders = Arrays.asList(
			new EmailSender(),
			new SMSSender()
		);
		
		NotificationService notificationService2 = new NotificationService(senders);
		notificationService2.notifyUser("Seu código de acesso é @eac82");
		
		System.out.println("\n=== Exemplo 3: Adicionando novo tipo de notificação ===");
		
		notificationService2.addNotificationSender(new PushNotificationSender());
		notificationService2.notifyUser("Nova mensagem!");
	}
	

	static class PushNotificationSender implements NotificationSender {
		@Override
		public void sendNotification(String message) {
			System.out.println(String.format("Push Notification \n%s\n", message));
		}
	}
}