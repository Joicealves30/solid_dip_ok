package model;

public class EmailSender implements NotificationSender {

	@Override
	public void sendNotification(String message) {
		System.out.println(String.format("Novo e-mail \n%s\n", message));
	}
	
	// Método específico mantido para compatibilidade
	public void sendEmail(String message) {
		sendNotification(message);
	}
}
