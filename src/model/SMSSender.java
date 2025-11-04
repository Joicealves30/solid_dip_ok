package model;

public class SMSSender implements NotificationSender {

	@Override
	public void sendNotification(String message) {
		System.out.println(String.format("Nova SMS \n%s\n", message));
	}
	
	// Método específico mantido para compatibilidade
	public void sendSMS(String message) {
		sendNotification(message);
	}
}
